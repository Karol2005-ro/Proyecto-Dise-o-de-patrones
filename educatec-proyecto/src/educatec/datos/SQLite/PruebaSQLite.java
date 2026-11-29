package educatec.datos.SQLite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class PruebaSQLite {

    public static void main(String[] args) {

    try {
        Class.forName("org.sqlite.JDBC");

        String url =
                "jdbc:sqlite:db-educatec/db-sqlite-educatec.db";

        try (Connection conexion =
                     DriverManager.getConnection(url)) {

            System.out.println("Conexión SQLite exitosa");

        }

    } catch (Exception ex) {
        ex.printStackTrace();
    }
}
}
