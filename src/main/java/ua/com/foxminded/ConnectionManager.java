package ua.com.foxminded;

import java.sql.*;

public class ConnectionManager {
    
    private static String url = "jdbc:postgresql://localhost:5433/school-console-app";
    private static String username = "postgres";
    private static String password = "1111";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }    
}
