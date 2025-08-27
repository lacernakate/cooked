package cooked.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import cooked.exceptions.DatabaseConnectionErrorException;

public class ConnectionController
{
    private static Connection connection;

    public static void initialize(String dbFilePath)
    {
        if (connection != null)
            return; // Already initialized
        
        Validate.notNull(dbFilePath, "Cannot initialize database on a null filepath");
        
        try
        {
            // Include jdbc:sqlite: prefix if it is not already in dbFilePath
            String dbFilePathFull = dbFilePath.startsWith("jdbc:sqlite:") ? dbFilePath : "jdbc:sqlite:" + dbFilePath;
            connection = DriverManager.getConnection(dbFilePathFull);
        }
        catch (SQLException ex)
        {
            throw new DatabaseConnectionErrorException("Couldn't initialize DB connection");
        }
    }

    public static Connection get()
    {
        if (connection == null)
            throw new DatabaseConnectionErrorException("Connection not initialized");
        
        return connection;
    }

    public static void close()
    {
        if (connection != null)
        {
            try
            {
                connection.close();
            }
            catch (SQLException ex)
            {
                throw new DatabaseConnectionErrorException("Couldn't close DB connection");
            }
            finally
            {
                connection = null;
            }
        }
    }

    public static void reset()
    {
        close();
    }

    public static boolean isInitialized()
    {
        return connection != null;
    }
}
