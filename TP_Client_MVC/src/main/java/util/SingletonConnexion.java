package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class SingletonConnexion {

    private static Connection connection;

    private SingletonConnexion() {}

    public static Connection getConnection() {
        try {
            if (connection == null) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/tp_clients",
                        "root", ""
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }
}
