package cooked.persistence.sqlite;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.UnitType;
import cooked.persistence.testerinterfaces.IPantryItemTableTester;

import java.sql.Connection;
import java.sql.DriverManager;

public class PantryItemDBTest 
{
    private Connection connection;
    private PantryItemDB pantryItemDB;

    @BeforeEach
    public void setUp() throws Exception
    {
        connection = DriverManager.getConnection("jdbc:sqlite::memory:");
        connection.setAutoCommit(false);

        SchemaInitializer.initializeSchema(connection);

        pantryItemDB = new PantryItemDB(connection);
        IPantryItemTableTester.setUp(); 
        seedTestPantryItems();
    }

    @AfterEach
    public void tearDown() throws Exception 
    {
        if (connection != null && !connection.isClosed()) 
        {
            connection.rollback();
            connection.close();
        }
    }

    @Test
    public void testAddPantryItem() 
    {
        IPantryItemTableTester.testAddPantryItem(pantryItemDB);
    }

    @Test
    public void testGetPantryItem() 
    {
        IPantryItemTableTester.testGetPantryItem(pantryItemDB);
    }

    @Test
    public void testGetAllPantryItems() 
    {
        IPantryItemTableTester.testGetAllPantryItems(pantryItemDB);
    }

    @Test
    public void testHasPantryItem() 
    {
        IPantryItemTableTester.testHasPantryItem(pantryItemDB);
    }

    @Test
    public void testEditPantryItemQuantity() 
    {
        IPantryItemTableTester.testEditPantryItemQuantity(pantryItemDB);
    }

    @Test
    public void testRemovePantryItem() 
    {
        IPantryItemTableTester.testRemovePantryItem(pantryItemDB);
    }

    // adding test items
    private void seedTestPantryItems()
    {
    
        Ingredient i1 = new Ingredient("Milk", UnitType.fromString("cup"));
        Ingredient i2 = new Ingredient("Honey", UnitType.fromString("tbsp"));
        Ingredient i3 = new Ingredient("Rice", UnitType.fromString("cup"));
        Ingredient i4 = new Ingredient("Chicken", UnitType.fromString("g"));
        Ingredient i5 = new Ingredient("Ground Beef", UnitType.fromString("g"));

        pantryItemDB.addPantryItem(new PantryItem(i1, 3));
        pantryItemDB.addPantryItem(new PantryItem(i2, 500));
        pantryItemDB.addPantryItem(new PantryItem(i3, 200));
        pantryItemDB.addPantryItem(new PantryItem(i4, 300));
        pantryItemDB.addPantryItem(new PantryItem(i5, 100));  
    }
}
