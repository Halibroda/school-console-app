import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.Test;

import ua.com.foxminded.ConnectionManager;

class ConnectionManagerTest {

    @Test
    void test() throws SQLException {
        try(Connection connection = ConnectionManager.getConnection()) {
            assertTrue(connection.isValid(1));
            assertFalse(connection.isClosed());
        }
    }

}
