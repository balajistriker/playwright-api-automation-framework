package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionManager {
    private static final String url = "jdbc:postgresql://localhost:5432/testdb";
    private static final String user = "testUser";
    private static final String password = "testpass";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            throw new RuntimeException("DB Connection failed", e);
        }
    }
}
