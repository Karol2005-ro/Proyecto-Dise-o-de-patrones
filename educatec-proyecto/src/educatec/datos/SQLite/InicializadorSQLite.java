
package educatec.datos.SQLite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public final class InicializadorSQLite {
    private static final List<String> TABLAS = List.of(
            "Alumno",
            "Carrera",
            "Curso",
            "Detalle_Matricula",
            "Matricula",
            "Nota",
            "Pago",
            "Usuario"
    );
    private InicializadorSQLite() {
    }

    public static void inicializar() {
        System.out.println(
    "BASE DE DATOS UTILIZADA: "
    + ConexionSQLite.obtenerRutaBaseDatos()
);
        try (Connection conexion = ConexionSQLite.obtenerConexion()) {

            for (String tabla : TABLAS) {
                verificarTabla(conexion, tabla);
            }

            System.out.println("Base de datos SQLite verificada correctamente.");
        } catch (SQLException ex) {
            throw new RuntimeException(
                    "Error al inicializar la base de datos: " + ex.getMessage(), ex);
        }
    }

    private static void verificarTabla(
            Connection conexion, String tabla) throws SQLException {
        String sql = "SELECT name FROM sqlite_master "
                + "WHERE type = 'table' AND name = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, tabla);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new SQLException(
                            "No se encontró la tabla: " + tabla);
                }
            }
        }
    }
}
