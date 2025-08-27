package cooked.persistence.sqlite;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import cooked.exceptions.DatabaseSchemaErrorException;
import cooked.persistence.DatabaseSeeder;

import java.sql.DatabaseMetaData;
import java.sql.ResultSet;

public class SchemaInitializer
{
    public static void initializeSchema(Connection connection)
    {
        try
        {
            // Read the entire SQL file as a String
            InputStream in = DatabaseSeeder.class.getResourceAsStream("/schema.sql");
            String sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            // Split statements on semicolon
            String[] statements = sql.split(";");
            // Execute each statement one by one
            try (Statement stmt = connection.createStatement())
            {
                for (String s : statements)
                {
                    String trimmed = s.trim();
                    if (!trimmed.isEmpty())
                    {
                        stmt.execute(trimmed);
                    }
                }
            }
            alterRecipeTable(connection);
        }
        catch (IOException ex)
        {
            throw new DatabaseSchemaErrorException("Couldn't read schema.sql file");
        }
        catch (SQLException ex)
        {
            throw new DatabaseSchemaErrorException("Couldn't initialize database schema");
        }
    }

    private static void alterRecipeTable(Connection connection)
    {
        String addUserOwnedColumn = "ALTER TABLE recipes ADD COLUMN isUserOwned INTEGER DEFAULT 0;";
        try
        {
            DatabaseMetaData dbMeta = connection.getMetaData();
            ResultSet rs = dbMeta.getColumns(null, null, "recipes", "isUserOwned");

            if (!rs.next())
            {
                try (Statement statement = connection.createStatement()) 
                {
                    statement.executeUpdate(addUserOwnedColumn);
                }
                catch (SQLException ex)
                {
                    throw new DatabaseSchemaErrorException("Couldn't alter table to add isUserOwned column");
                }
            }
            rs.close();
        }
        catch(SQLException ex)
        {
            throw new DatabaseSchemaErrorException("Couldn't alter table to add isUserOwned column");
        }
    }
}
