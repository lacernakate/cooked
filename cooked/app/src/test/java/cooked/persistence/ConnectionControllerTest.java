package cooked.persistence;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import cooked.exceptions.DatabaseConnectionErrorException;

public class ConnectionControllerTest {

    @Test
    public void testInitializeAndClose()
    {
        String dbUrl = "jdbc:sqlite::memory:";

        ConnectionController.initialize(dbUrl);
        assertNotNull(ConnectionController.get());

        // Initializing a second time shouldn't throw (should just do nothing)
        assertDoesNotThrow(() -> ConnectionController.initialize(dbUrl));

        ConnectionController.close();
        assertThrows(DatabaseConnectionErrorException.class, ConnectionController::get);
    }

}