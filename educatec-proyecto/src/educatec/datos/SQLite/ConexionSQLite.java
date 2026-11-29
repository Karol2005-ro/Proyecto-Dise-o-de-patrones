// dado que no quiero romper nada, ya de por si estoy haciendo cambios bastante grandes para implementar la DB...
// lo que hare sera dejar que este archivo se encarge de lo critico para la db, porque sino tendremos que cada dao va a
// crear sus propias conexciones, cosa de ademas de insegura es impractica...

// haré algo como:
// 1. especificar la ubicación del archivo .db.
// 2. abrir conexiones JDBC.
// 3. configurar las opciones necesarias de SQLite.
// 4. centralizar la creación de conexiones.

package educatec.datos.SQLite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionSQLite {

    private static final String URL =
        "jdbc:sqlite:educatec.db";

    private ConexionSQLite() {
    }

    public static Connection obtenerConexion()
            throws SQLException {

        Connection conexion =
            DriverManager.getConnection(URL);

        try (var statement =
                 conexion.createStatement()) {

            statement.execute(
                "PRAGMA foreign_keys = ON"
            );
        }

        return conexion;
    }
}
