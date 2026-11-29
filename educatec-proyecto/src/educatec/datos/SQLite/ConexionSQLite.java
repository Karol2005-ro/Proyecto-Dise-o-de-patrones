// dado que no quiero romper nada, ya de por si estoy haciendo cambios bastante grandes para implementar la DB...
// lo que hare sera dejar que este archivo se encarge de lo critico para la db, porque sino tendremos que cada dao va a
// crear sus propias conexciones, cosa de ademas de insegura es impractica...

// haré algo como:
// 1. especificar la ubicación del archivo .db.                 (listo)
// 2. abrir conexiones JDBC.                                    (listo)
// 3. configurar las opciones necesarias de SQLite.             (listo)
// 4. centralizar la creación de conexiones.                    (pendiente)

package educatec.datos.SQLite;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class ConexionSQLite {

    private static final Path DIRECTORIO_PROYECTO =
            Paths.get(System.getProperty("user.dir"))
                 .toAbsolutePath()
                 .normalize();

    // ubicacion de fichero
    private static final Path RUTA_BASE_DATOS =
            DIRECTORIO_PROYECTO
                    .resolve("db-educatec")
                    .resolve("db-sqlite-educatec.db");

    private static final String URL =
            "jdbc:sqlite:" + RUTA_BASE_DATOS;

    private ConexionSQLite() {} // NO TOCAR

    // conexion a la db, esto debe usar cada DAO
    public static Connection obtenerConexion()
            throws SQLException {

        verificarArchivoBaseDatos();

        Connection conexion =
                DriverManager.getConnection(URL);

        try {
            configurarConexion(conexion);
            return conexion;

        } catch (SQLException ex) {
            try {
                conexion.close();
            } catch (SQLException errorCierre) {
                ex.addSuppressed(errorCierre);
            }

            throw ex;
        }
    }

    // apra evitar errores de directorio.
    private static void verificarArchivoBaseDatos()
            throws SQLException {

        if (!Files.exists(RUTA_BASE_DATOS)) {
            throw new SQLException(
                    "No se encontró la base de datos en: "
                    + RUTA_BASE_DATOS
            );
        }

        if (!Files.isRegularFile(RUTA_BASE_DATOS)) {
            throw new SQLException(
                    "La ruta de la base de datos no es un archivo: "
                    + RUTA_BASE_DATOS
            );
        }
    }

    // opciones para cada conexion
    private static void configurarConexion(
            Connection conexion) throws SQLException {

        try (Statement statement =
                     conexion.createStatement()) {

            statement.execute(
                    "PRAGMA foreign_keys = ON"
            );
        }
    }

    public static Path obtenerRutaBaseDatos() {
        return RUTA_BASE_DATOS;
    }
}
