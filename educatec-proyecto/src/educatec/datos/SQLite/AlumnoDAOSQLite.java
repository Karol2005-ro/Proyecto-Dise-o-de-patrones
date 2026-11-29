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

    private static final String SQL_LISTAR =
            "SELECT * FROM Alumno ORDER BY apellidos, nombres";

    private static final String SQL_BUSCAR =
            "SELECT * FROM Alumno " +
            "WHERE dni LIKE ? " +
            "OR nombres LIKE ? " +
            "OR apellidos LIKE ? " +
            "OR email LIKE ? " +
            "ORDER BY apellidos, nombres";

    private static final String SQL_BUSCAR_POR_ID =
            "SELECT * FROM Alumno WHERE id = ?";

    private static final String SQL_BUSCAR_POR_DNI =
            "SELECT * FROM Alumno WHERE dni = ?";

    private static final String SQL_INSERTAR =
            "INSERT INTO Alumno " +
            "(dni, nombres, apellidos, email, modalidad, escala_pension, id_carrera) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE Alumno SET " +
            "dni = ?, " +
            "nombres = ?, " +
            "apellidos = ?, " +
            "email = ?, " +
            "modalidad = ?, " +
            "escala_pension = ?, " +
            "id_carrera = ? " +
            "WHERE id = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM Alumno WHERE id = ?";

    @Override
    public Optional<Alumno> buscarPorId(int id) {
        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_BUSCAR_POR_ID)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearAlumno(rs));
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al buscar alumno por ID: " + ex.getMessage(), ex);
        }

        return Optional.empty();
    }

    @Override
    public Optional<Alumno> buscarPorDni(String dni) {
        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_BUSCAR_POR_DNI)) {

            ps.setString(1, dni);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearAlumno(rs));
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al buscar alumno por DNI: " + ex.getMessage(), ex);
        }

        return Optional.empty();
    }

    @Override
    public Alumno insertar(Alumno alumno) {
        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_INSERTAR)) {

            establecerParametros(ps, alumno);

            ps.executeUpdate();

            // Recuperar el ID autogenerado por SQLite.
            try (PreparedStatement consulta =
                         conexion.prepareStatement("SELECT last_insert_rowid()");
                 ResultSet rs = consulta.executeQuery()) {

                if (rs.next()) {
                    alumno.setId(rs.getInt(1));
                }
            }

            return alumno;

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al insertar alumno: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void actualizar(Alumno alumno) {
        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_ACTUALIZAR)) {

            establecerParametros(ps, alumno);
            ps.setInt(8, alumno.getId());

            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al actualizar alumno: " + ex.getMessage(), ex);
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
                    "Error al eliminar alumno: " + ex.getMessage(), ex);
        }
    }

    private void establecerParametros(
            PreparedStatement ps,
            Alumno alumno) throws SQLException {

        ps.setString(1, alumno.getDni());
        ps.setString(2, alumno.getNombres());
        ps.setString(3, alumno.getApellidos());
        ps.setString(4, alumno.getEmail());

        ps.setString(5, alumno.getModalidad().name());
        ps.setString(6, alumno.getEscalaPension().name());

        ps.setInt(7, alumno.getIdCarrera());
    }

    private Alumno mapearAlumno(ResultSet rs) throws SQLException {
        return new Alumno(
                rs.getInt("id"),
                rs.getString("dni"),
                rs.getString("nombres"),
                rs.getString("apellidos"),
                rs.getString("email"),
                ModalidadAlumno.valueOf(rs.getString("modalidad")),
                Escala.valueOf(rs.getString("escala_pension")),
                rs.getInt("id_carrera")
        );
    }

    @Override
    public List<Alumno> listarTodos() {
        List<Alumno> alumnos = new ArrayList<>();

        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                alumnos.add(mapearAlumno(rs));
            }

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al listar alumnos: " + ex.getMessage(), ex);
        }

        return alumnos;
    }
}

