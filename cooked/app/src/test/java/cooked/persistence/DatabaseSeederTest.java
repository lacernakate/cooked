package cooked.persistence;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cooked.persistence.sqlite.SchemaInitializer;

public class DatabaseSeederTest
{
    Connection connection;

    @BeforeEach
    public void setup() throws Exception
    {
        connection = DriverManager.getConnection("jdbc:sqlite::memory:");
        connection.setAutoCommit(false); // Begin transaction

        SchemaInitializer.initializeSchema(connection);

        DatabaseSeeder.seed(connection, List.of("/seed_test.sql"));
    }

    // Undo changes after each test
    @AfterEach
    public void teardown() throws Exception
    {
        if (connection != null && !connection.isClosed())
        {
            connection.rollback();  // Roll back everything done in the test
            connection.close();
        }
    }

    @Test
    public void testSeededNoteExists() throws Exception
    {  
        assertNotNull(DatabaseSeeder.class.getResourceAsStream("/seed_test.sql"), "Could not find seed_test.sql on classpath!");
        try (Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("SELECT COUNT(*) FROM ingredients"))
        {
            assertTrue(rs.next());
            assertTrue(rs.getInt(1) >= 1);
        }
    }
}