
package educatec.datos.SQLite;

import educatec.datos.dao.IMatriculaDAO;
import educatec.modelo.entidad.DetalleMatricula;
import educatec.modelo.entidad.Matricula;
import educatec.modelo.enums.EstadoMatricula;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MatriculaDAOSQLite implements IMatriculaDAO {

    @Override
    public Optional<Matricula> buscarPorId(int id) {
        String sql = "SELECT * FROM Matricula WHERE id = ?";

        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearMatricula(rs, conexion));
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Error al buscar matrícula", ex);
        }

        return Optional.empty();
    }

    @Override
    public List<Matricula> listarTodos() {
        List<Matricula> matriculas = new ArrayList<>();
        String sql = "SELECT * FROM Matricula ORDER BY id";

        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                matriculas.add(mapearMatricula(rs, conexion));
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Error al listar matrículas", ex);
        }

        return matriculas;
    }

    @Override
    public Matricula insertar(Matricula matricula) {
        String sql = "INSERT INTO Matricula "
                + "(id_alumno, periodo_academico, fecha_matricula, monto_total, estado) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionSQLite.obtenerConexion()) {
            conexion.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                    establecerParametros(ps, matricula);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conexion.prepareStatement(
                        "SELECT last_insert_rowid()");
                     ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        matricula.setId(rs.getInt(1));
                    }
                }

                insertarDetalles(conexion, matricula);

                conexion.commit();
                return matricula;

            } catch (SQLException ex) {
                conexion.rollback();
                throw ex;
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Error al insertar matrícula", ex);
        }
    }

    @Override
    public void actualizar(Matricula matricula) {
        String sql = "UPDATE Matricula SET "
                + "id_alumno = ?, periodo_academico = ?, "
                + "fecha_matricula = ?, monto_total = ?, estado = ? "
                + "WHERE id = ?";

        try (Connection conexion = ConexionSQLite.obtenerConexion()) {
            conexion.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                    establecerParametros(ps, matricula);
                    ps.setInt(6, matricula.getId());
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conexion.prepareStatement(
                        "DELETE FROM Detalle_Matricula WHERE id_matricula = ?")) {
                    ps.setInt(1, matricula.getId());
                    ps.executeUpdate();
                }

                insertarDetalles(conexion, matricula);

                conexion.commit();

            } catch (SQLException ex) {
                conexion.rollback();
                throw ex;
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Error al actualizar matrícula", ex);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM Matricula WHERE id = ?";

        try (Connection conexion = ConexionSQLite.obtenerConexion()) {
            conexion.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conexion.prepareStatement(
                        "DELETE FROM Detalle_Matricula WHERE id_matricula = ?")) {
                    ps.setInt(1, id);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                    ps.setInt(1, id);
                    ps.executeUpdate();
                }

                conexion.commit();

            } catch (SQLException ex) {
                conexion.rollback();
                throw ex;
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Error al eliminar matrícula", ex);
        }
    }

    @Override
    public List<Matricula> listarPorAlumno(int idAlumno) {
        List<Matricula> matriculas = new ArrayList<>();
        String sql = "SELECT * FROM Matricula WHERE id_alumno = ? ORDER BY id";

        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idAlumno);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    matriculas.add(mapearMatricula(rs, conexion));
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Error al listar matrículas del alumno", ex);
        }

        return matriculas;
    }

    @Override
    public int contarPorCurso(int idCurso, String periodoAcademico) {
        String sql = "SELECT COUNT(DISTINCT m.id) "
                + "FROM Matricula m "
                + "INNER JOIN Detalle_Matricula d ON m.id = d.id_matricula "
                + "WHERE d.id_curso = ? "
                + "AND m.periodo_academico = ? "
                + "AND m.estado <> ?";

        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idCurso);
            ps.setString(2, periodoAcademico);
            ps.setString(3, EstadoMatricula.ANULADO.name());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Error al contar matrículas por curso", ex);
        }

        return 0;
    }

    @Override
    public boolean existeDetalleDeCurso(int idCurso) {
        String sql = "SELECT COUNT(*) FROM Detalle_Matricula WHERE id_curso = ?";

        try (Connection conexion = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idCurso);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Error al consultar detalles del curso", ex);
        }
    }

    private void establecerParametros(
            PreparedStatement ps, Matricula matricula) throws SQLException {

        ps.setInt(1, matricula.getIdAlumno());
        ps.setString(2, matricula.getPeriodoAcademico());
        ps.setString(3, matricula.getFechaMatricula().toString());
        ps.setDouble(4, matricula.getMontoTotal());
        ps.setString(5, matricula.getEstado().name());
    }

    private void insertarDetalles(
            Connection conexion, Matricula matricula) throws SQLException {

        String sql = "INSERT INTO Detalle_Matricula "
                + "(id_matricula, id_curso, costo_adicional, tipo_taller_decorator) "
                + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            for (DetalleMatricula detalle : matricula.getDetalles()) {
                ps.setInt(1, matricula.getId());
                ps.setInt(2, detalle.getIdCurso());
                ps.setDouble(3, detalle.getCostoAdicional());
                ps.setString(4, detalle.getTipoTallerDecorator());
                ps.addBatch();
            }

            ps.executeBatch();
        }
    }

    private Matricula mapearMatricula(
            ResultSet rs, Connection conexion) throws SQLException {

        Matricula matricula = new Matricula(
                rs.getInt("id"),
                rs.getInt("id_alumno"),
                rs.getString("periodo_academico"),
                LocalDate.parse(rs.getString("fecha_matricula")),
                rs.getDouble("monto_total"),
                EstadoMatricula.valueOf(rs.getString("estado"))
        );

        String sql = "SELECT * FROM Detalle_Matricula WHERE id_matricula = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, matricula.getId());

            try (ResultSet rsDetalle = ps.executeQuery()) {
                while (rsDetalle.next()) {
                    DetalleMatricula detalle = new DetalleMatricula(
                            rsDetalle.getInt("id"),
                            rsDetalle.getInt("id_matricula"),
                            rsDetalle.getInt("id_curso"),
                            rsDetalle.getDouble("costo_adicional"),
                            rsDetalle.getString("tipo_taller_decorator")
                    );

                    matricula.getDetalles().add(detalle);
                }
            }
        }

        return matricula;
    }
}
