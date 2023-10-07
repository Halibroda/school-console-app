package ua.com.foxminded;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.Test;

import ua.com.foxminded.dao.ConnectionManager;

class ConnectionManagerTest {

    @Test
    void getConnection_createConnection_connected() {
        Connection connection = null;
        try {

            ConnectionManager connectionManager = ConnectionManager.getInstance();
            connection = connectionManager.getConnection();
            assertNotNull(connection);
            assertFalse(connection.isClosed());
        } catch (SQLException e) {
            fail("Exception thrown: " + e.getMessage());
        }
    }
}
