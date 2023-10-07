package ua.com.foxminded.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {
    
    private static final String URL = "jdbc:postgresql://localhost:5433/school-console-app";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "1111";
    
    public ConnectionManager() {}
    
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
