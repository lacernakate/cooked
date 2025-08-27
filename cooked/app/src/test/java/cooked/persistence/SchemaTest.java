package cooked.persistence;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import org.junit.jupiter.api.Test;

import cooked.persistence.sqlite.SchemaInitializer;

public class SchemaTest
{
    @Test
    public void testCreatesTables() throws Exception
    {
        Connection connection = DriverManager.getConnection("jdbc:sqlite::memory:");
        SchemaInitializer.initializeSchema(connection);

        // Check that the ingredients table exists
        ResultSet rs = connection.createStatement().executeQuery(
            "SELECT name FROM sqlite_master WHERE type='table' AND name='ingredients'"
        );
        assertTrue(rs.next());
    }
}