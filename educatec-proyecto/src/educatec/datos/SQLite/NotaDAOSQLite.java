
package educatec.datos.SQLite;

import educatec.datos.dao.INotaDAO;
import educatec.modelo.entidad.Nota;
import educatec.modelo.enums.TipoEvaluacion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NotaDAOSQLite implements INotaDAO {

    @Override
    public Optional<Nota> buscarPorId(int id) {
        String sql = "SELECT * FROM Nota WHERE id = ?";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearNota(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException ex) {
            throw new RuntimeException("Error al buscar nota", ex);
        }
    }

    @Override
    public List<Nota> listarTodos() {
        List<Nota> notas = new ArrayList<>();
        String sql = "SELECT * FROM Nota ORDER BY id";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                notas.add(mapearNota(rs));
            }

            return notas;

        } catch (SQLException ex) {
            throw new RuntimeException("Error al listar notas", ex);
        }
    }

    @Override
    public Nota registrar(Nota nota) {
        String sql = "INSERT INTO Nota "
                + "(id_matricula, id_curso, calificacion, "
                + "evaluacion_tipo, id_alumno) "
                + "SELECT ?, ?, ?, ?, id_alumno "
                + "FROM Matricula WHERE id = ?";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, nota.getIdMatricula());
            ps.setInt(2, nota.getIdCurso());
            ps.setDouble(3, nota.getCalificacion());
            ps.setString(4, nota.getEvaluacionTipo().name());
            ps.setInt(5, nota.getIdMatricula());

            if (ps.executeUpdate() == 0) {
                throw new IllegalArgumentException(
                        "No existe la matrícula indicada.");
            }

            try (PreparedStatement consulta =
                         con.prepareStatement("SELECT last_insert_rowid()");
                 ResultSet rs = consulta.executeQuery()) {

                if (rs.next()) {
                    nota.setId(rs.getInt(1));
                }
            }

            return nota;

        } catch (SQLException ex) {
            throw new RuntimeException("Error al registrar nota", ex);
        }
    }

    @Override
    public List<Nota> listarPorMatricula(int idMatricula) {
        List<Nota> notas = new ArrayList<>();
        String sql = "SELECT * FROM Nota "
                + "WHERE id_matricula = ? ORDER BY id";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMatricula);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    notas.add(mapearNota(rs));
                }
            }

            return notas;

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al listar notas por matrícula", ex);
        }
    }

    private Nota mapearNota(ResultSet rs) throws SQLException {
        return new Nota(
                rs.getInt("id"),
                rs.getInt("id_matricula"),
                rs.getInt("id_curso"),
                rs.getDouble("calificacion"),
                TipoEvaluacion.valueOf(
                        rs.getString("evaluacion_tipo"))
        );
    }
}
