
package educatec.datos.SQLite;

import educatec.datos.dao.IAlumnoDAO;
import educatec.modelo.entidad.Alumno;
import educatec.modelo.enums.Escala;
import educatec.modelo.enums.ModalidadAlumno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlumnoDAOSQLite implements IAlumnoDAO {

    // BUSCAR POR ID
    @Override
    public Optional<Alumno> buscarPorId(int id) {

        String sql = """
            SELECT *
            FROM Alumno
            WHERE id = ?
        """;

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(mapearAlumno(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException ex) {
            throw error("buscar alumno por ID", ex);
        }
    }

    // LISTAR TODOS
    @Override
    public List<Alumno> listarTodos() {

        List<Alumno> alumnos = new ArrayList<>();

        String sql = """
            SELECT *
            FROM Alumno
            ORDER BY id
        """;

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                alumnos.add(mapearAlumno(rs));
            }

            return alumnos;

        } catch (SQLException ex) {
            throw error("listar alumnos", ex);
        }
    }

    // INSERTAR
    @Override
    public Alumno insertar(Alumno entidad) {

        String sql = """
            INSERT INTO Alumno (
                dni,
                nombres,
                apellidos,
                email,
                modalidad,
                escala_pension,
                id_carrera
            )
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, entidad.getDni());
            ps.setString(2, entidad.getNombres());
            ps.setString(3, entidad.getApellidos());

            if (entidad.getEmail() == null) {
                ps.setNull(4, java.sql.Types.VARCHAR);
            } else {
                ps.setString(4, entidad.getEmail());
            }

            ps.setString(5, entidad.getModalidad().name());
            ps.setString(6, entidad.getEscalaPension().name());

            // En el esquema proporcionado id_carrera es TEXT.
            ps.setString(7, String.valueOf(entidad.getIdCarrera()));

            ps.executeUpdate();

            // Obtener el ID generado por SQLite
            try (PreparedStatement psId =
                         con.prepareStatement(
                                 "SELECT last_insert_rowid()");
                 ResultSet rs = psId.executeQuery()) {

                if (rs.next()) {
                    entidad.setId(rs.getInt(1));
                }
            }

            return entidad;

        } catch (SQLException ex) {
            throw error("insertar alumno", ex);
        }
    }

    // ACTUALIZAR
    @Override
    public void actualizar(Alumno entidad) {

        String sql = """
            UPDATE Alumno
            SET dni = ?,
                nombres = ?,
                apellidos = ?,
                email = ?,
                modalidad = ?,
                escala_pension = ?,
                id_carrera = ?
            WHERE id = ?
        """;

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, entidad.getDni());
            ps.setString(2, entidad.getNombres());
            ps.setString(3, entidad.getApellidos());

            if (entidad.getEmail() == null) {
                ps.setNull(4, java.sql.Types.VARCHAR);
            } else {
                ps.setString(4, entidad.getEmail());
            }

            ps.setString(5, entidad.getModalidad().name());
            ps.setString(6, entidad.getEscalaPension().name());
            ps.setString(7, String.valueOf(entidad.getIdCarrera()));
            ps.setInt(8, entidad.getId());

            int filas = ps.executeUpdate();

            if (filas == 0) {
                throw new IllegalArgumentException(
                        "No existe el alumno con ID: "
                        + entidad.getId()
                );
            }

        } catch (SQLException ex) {
            throw error("actualizar alumno", ex);
        }
    }

    // ELIMINAR
    @Override
    public void eliminar(int id) {

        String sql = """
            DELETE FROM Alumno
            WHERE id = ?
        """;

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas == 0) {
                throw new IllegalArgumentException(
                        "No existe el alumno con ID: " + id
                );
            }

        } catch (SQLException ex) {
            throw error("eliminar alumno", ex);
        }
    }

    // BUSCAR POR DNI
    @Override
    public Optional<Alumno> buscarPorDni(String dni) {

        String sql = """
            SELECT *
            FROM Alumno
            WHERE dni = ?
        """;

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dni);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(mapearAlumno(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException ex) {
            throw error("buscar alumno por DNI", ex);
        }
    }

    // CONVERTIR RESULTSET A ALUMNO
    private Alumno mapearAlumno(ResultSet rs)
            throws SQLException {

        return new Alumno(
                rs.getInt("id"),
                rs.getString("dni"),
                rs.getString("nombres"),
                rs.getString("apellidos"),
                rs.getString("email"),
                ModalidadAlumno.valueOf(
                        rs.getString("modalidad")
                ),
                Escala.valueOf(
                        rs.getString("escala_pension")
                ),
                rs.getInt("id_carrera")
        );
    }

    // MANEJO DE ERRORES SQL
    private IllegalStateException error(
            String operacion,
            SQLException ex) {

        return new IllegalStateException(
                "Error al " + operacion + ": "
                + ex.getMessage(),
                ex
        );
    }
}
