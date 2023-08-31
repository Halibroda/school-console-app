package ua.com.foxminded;

import java.sql.*;

public class Main {
    
    private static Connection connection;
    
    public static void main(String[] args) {
        try {
            connection = ConnectionManager.getConnection();
        } catch (SQLException e) {
            System.out.println("SQLException in connecting");
        }
    }

}
