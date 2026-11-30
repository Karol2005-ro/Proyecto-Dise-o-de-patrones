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

    // ubicacion del fichero: se busca hacia arriba desde la carpeta de trabajo
    private static final Path RUTA_BASE_DATOS = localizarBaseDatos();

    private static final String URL =
            "jdbc:sqlite:" + RUTA_BASE_DATOS;

    private ConexionSQLite() {} // NO TOCAR

    // Sube de carpeta en carpeta hasta encontrar db-educatec/db-sqlite-educatec.db
    // Así funciona aunque se ejecute desde educatec-proyecto/ u otra subcarpeta.
    private static Path localizarBaseDatos() {
        Path actual = DIRECTORIO_PROYECTO;

        while (actual != null) {
            Path candidata = actual
                    .resolve("db-educatec")
                    .resolve("db-sqlite-educatec.db");

            if (Files.isRegularFile(candidata)) {
                return candidata;
            }
            actual = actual.getParent();
        }

        // si no la encuentra, deja la ruta por defecto para que el error sea claro
        return DIRECTORIO_PROYECTO
                .resolve("db-educatec")
                .resolve("db-sqlite-educatec.db");
    }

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

    // para evitar errores de directorio.
    private static void verificarArchivoBaseDatos()
            throws SQLException {

        if (!Files.exists(RUTA_BASE_DATOS)) {
            throw new SQLException(
                    "No se encontró la base de datos en: "
                    + RUTA_BASE_DATOS
                    + " (directorio de trabajo: " + DIRECTORIO_PROYECTO + ")"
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