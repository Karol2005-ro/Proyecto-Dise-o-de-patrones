package educatec.datos.SQLite;

import educatec.datos.dao.ICursoDAO;
import educatec.modelo.entidad.Curso;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CursoDAOSQLite implements ICursoDAO {

    private static final String SQL_BUSCAR_POR_ID =  "SELECT * FROM Curso WHERE id = ?";

    private static final String SQL_BUSCAR_POR_CODIGO = "SELECT * FROM Curso WHERE codigo = ?";

    private static final String SQL_LISTAR = "SELECT * FROM Curso ORDER BY codigo";

    private static final String SQL_LISTAR_POR_CARRERA = "SELECT * FROM Curso WHERE id_carrera = ? ORDER BY codigo";

    private static final String SQL_INSERTAR =
            "INSERT INTO Curso " +
            "(codigo, nombre, creditos, horas_lectivas, id_carrera, codigo_prerrequisito) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE Curso SET " +
            "codigo = ?, " +
            "nombre = ?, " +
            "creditos = ?, " +
            "horas_lectivas = ?, " +
            "id_carrera = ?, " +
            "codigo_prerrequisito = ? " +
            "WHERE id = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM Curso WHERE id = ?";

    @Override
    public Optional<Curso> buscarPorId(int id) {
        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_BUSCAR_POR_ID)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearCurso(rs));
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al buscar curso por ID: " + ex.getMessage(), ex);
        }

        return Optional.empty();
    }

    @Override
    public Optional<Curso> buscarPorCodigo(String codigo) {
        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_BUSCAR_POR_CODIGO)) {
            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearCurso(rs));
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al buscar curso por código: " + ex.getMessage(), ex);
        }

        return Optional.empty();
    }

    @Override
    public List<Curso> listarTodos() {
        List<Curso> cursos = new ArrayList<>();

        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cursos.add(mapearCurso(rs));
            }

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al listar cursos: " + ex.getMessage(), ex);
        }

        return cursos;
    }

    @Override
    public List<Curso> listarPorCarrera(int idCarrera) {
        List<Curso> cursos = new ArrayList<>();

        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_LISTAR_POR_CARRERA)) {
            ps.setInt(1, idCarrera);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    cursos.add(mapearCurso(rs));
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al listar cursos por carrera: " + ex.getMessage(), ex);
        }
        return cursos;
    }

    @Override
    public Curso insertar(Curso curso) {
        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_INSERTAR)) {
            establecerParametros(ps, curso);
            ps.executeUpdate();

            try (PreparedStatement consulta =
                         conexion.prepareStatement("SELECT last_insert_rowid()");
                 ResultSet rs = consulta.executeQuery()) {

                if (rs.next()) {
                    curso.setId(rs.getInt(1));
                }
            }
            return curso;
        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al insertar curso: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void actualizar(Curso curso) {
        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_ACTUALIZAR)) {
            establecerParametros(ps, curso);
            ps.setInt(7, curso.getId());

            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al actualizar curso: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void eliminar(int id) {
        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_ELIMINAR)) {
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al eliminar curso: " + ex.getMessage(), ex);
        }
    }

    private void establecerParametros(
            PreparedStatement ps,
            Curso curso) throws SQLException {

        ps.setString(1, curso.getCodigo());
        ps.setString(2, curso.getNombre());
        ps.setInt(3, curso.getCreditos());
        ps.setInt(4, curso.getHorasLectivas());
        ps.setInt(5, curso.getIdCarrera());
        ps.setString(6, curso.getCodigoPrerrequisito());
    }

    private Curso mapearCurso(ResultSet rs) throws SQLException {
        return new Curso(
                rs.getInt("id"),
                rs.getString("codigo"),
                rs.getString("nombre"),
                rs.getInt("creditos"),
                rs.getInt("horas_lectivas"),
                rs.getInt("id_carrera"),
                rs.getString("codigo_prerrequisito")
        );
    }
}