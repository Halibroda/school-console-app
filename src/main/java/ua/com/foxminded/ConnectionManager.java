package ua.com.foxminded;

import java.sql.*;

public class ConnectionManager {
    
    private static final String URL = "jdbc:postgresql://localhost:5433/school-console-app";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "1111";
    
    private static ConnectionManager connectionManager = null;
    
    private ConnectionManager() {}
    
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
    
    public static ConnectionManager getInstance() {
        if (connectionManager == null) {
            connectionManager = new ConnectionManager();
        }
        return connectionManager;
    }
}
