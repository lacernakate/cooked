package cooked.persistence.sqlite;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import cooked.persistence.testerinterfaces.IIngredientTableTester;

import java.sql.Connection;
import java.sql.DriverManager;

public class IngredientDBTest 
{
    private IngredientDB ingredientDB;
    private Connection connection;

    @BeforeEach
    public void initializeDB() throws Exception
    {
        connection = DriverManager.getConnection("jdbc:sqlite::memory:");
        connection.setAutoCommit(false); // Begin transaction

        SchemaInitializer.initializeSchema(connection);

        ingredientDB = new IngredientDB(connection);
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
    public void testAddIngredient() 
    {
        IIngredientTableTester.testAddIngredient(ingredientDB);
    }

    @Test
    public void testGetIngredient()
    {
        IIngredientTableTester.testGetIngredient(ingredientDB);
    }

    @Test
    public void testGetIngredientsContaining() 
    {
        IIngredientTableTester.testGetIngredientsContaining(ingredientDB);
    }
}