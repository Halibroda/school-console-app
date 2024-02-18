package ua.com.foxminded;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.Test;

import ua.com.foxminded.dao.ConnectionManager;

class ConnectionManagerTest {

    @Test
    void getConnection_createConnection_connected() throws SQLException, IOException {
        ConnectionManager connectionManager = new ConnectionManager();
        try (Connection connection = connectionManager.getConnection();) {
            assertNotNull(connection);
            assertFalse(connection.isClosed());
        }
    }
}
