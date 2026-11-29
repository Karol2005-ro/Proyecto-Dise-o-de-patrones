
package educatec.datos.SQLite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import educatec.datos.dao.ICarreraDAO;
import educatec.modelo.entidad.Carrera;

public class CarreraDAOSQLite implements ICarreraDAO {

    @Override
    public Optional<Carrera> buscarPorId(int id) {
        String sql = "SELECT * FROM Carrera WHERE id = ?";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearCarrera(rs));
                }
            }

            return Optional.empty();
        } catch (SQLException e) {
            throw new IllegalStateException("Error al buscar carrera", e);
        }
    }

    @Override
    public List<Carrera> listarTodos() {
        List<Carrera> carreras = new ArrayList<>();
        String sql = "SELECT * FROM Carrera ORDER BY id";
        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                carreras.add(mapearCarrera(rs));
            }
            return carreras;
        } catch (SQLException e) {
            throw new IllegalStateException("Error al listar carreras", e);
        }
    }

    @Override
    public Carrera insertar(Carrera entidad) {
        String sql = """
            INSERT INTO Carrera (codigo, nombre, facultad)
            VALUES (?, ?, ?)
            """;

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, entidad.getCodigo());
            ps.setString(2, entidad.getNombre());
            ps.setString(3, entidad.getFacultad());
            ps.executeUpdate();

            try (PreparedStatement psId =
                    con.prepareStatement("SELECT last_insert_rowid()");
                 ResultSet rs = psId.executeQuery()) {
                if (rs.next()) {
                    entidad.setId(rs.getInt(1));
                }
            }
            return entidad;

        } catch (SQLException e) {
            throw new IllegalStateException("Error al insertar carrera", e);
        }
    }

    @Override
    public void actualizar(Carrera entidad) {
        String sql = """
            UPDATE Carrera
            SET codigo = ?, nombre = ?, facultad = ?
            WHERE id = ?
            """;

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, entidad.getCodigo());
            ps.setString(2, entidad.getNombre());
            ps.setString(3, entidad.getFacultad());
            ps.setInt(4, entidad.getId());
            if (ps.executeUpdate() == 0) {
                throw new IllegalArgumentException(
                    "No existe la carrera con ID: " + entidad.getId()
                );
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Error al actualizar carrera", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM Carrera WHERE id = ?";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            if (ps.executeUpdate() == 0) {
                throw new IllegalArgumentException(
                    "No existe la carrera con ID: " + id
                );
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Error al eliminar carrera", e);
        }
    }

    private Carrera mapearCarrera(ResultSet rs) throws SQLException {
        return new Carrera(
            rs.getInt("id"),
            rs.getString("codigo"),
            rs.getString("nombre"),
            rs.getString("facultad")
        );
    }
}
