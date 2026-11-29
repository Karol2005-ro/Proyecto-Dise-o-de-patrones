
package educatec.datos.SQLite;

import educatec.datos.dao.IPagoDAO;
import educatec.modelo.entidad.Pago;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PagoDAOSQLite implements IPagoDAO {

    @Override
    public Optional<Pago> buscarPorId(int id) {
        String sql = "SELECT * FROM Pago WHERE id = ?";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearPago(rs));
                }
            }

            return Optional.empty();

        } catch (SQLException ex) {
            throw new RuntimeException("Error al buscar pago", ex);
        }
    }

    @Override
    public List<Pago> listarTodos() {
        List<Pago> pagos = new ArrayList<>();
        String sql = "SELECT * FROM Pago ORDER BY id";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                pagos.add(mapearPago(rs));
            }

            return pagos;

        } catch (SQLException ex) {
            throw new RuntimeException("Error al listar pagos", ex);
        }
    }

    @Override
    public Pago registrar(Pago pago) {
        String sql = "INSERT INTO Pago "
                + "(id_matricula, monto, fecha_pago, "
                + "codigo_operacion_banco, estado_pago) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pago.getIdMatricula());
            ps.setDouble(2, pago.getMonto());
            ps.setString(3, pago.getFechaPago().toString());
            ps.setString(4, pago.getCodigoOperacionBanco());
            ps.setString(5, pago.getEstadoPago());

            ps.executeUpdate();

            try (PreparedStatement consulta =
                         con.prepareStatement("SELECT last_insert_rowid()");
                 ResultSet rs = consulta.executeQuery()) {

                if (rs.next()) {
                    pago.setId(rs.getInt(1));
                }
            }

            return pago;

        } catch (SQLException ex) {
            throw new RuntimeException("Error al registrar pago", ex);
        }
    }

    @Override
    public List<Pago> listarPorMatricula(int idMatricula) {
        List<Pago> pagos = new ArrayList<>();
        String sql = "SELECT * FROM Pago "
                + "WHERE id_matricula = ? ORDER BY id";

        try (Connection con = ConexionSQLite.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMatricula);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    pagos.add(mapearPago(rs));
                }
            }

            return pagos;

        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al listar pagos por matrícula", ex);
        }
    }

    private Pago mapearPago(ResultSet rs) throws SQLException {
        return new Pago(
                rs.getInt("id"),
                rs.getInt("id_matricula"),
                rs.getDouble("monto"),
                LocalDate.parse(rs.getString("fecha_pago")),
                rs.getString("codigo_operacion_banco"),
                rs.getString("estado_pago")
        );
    }
}
