package cooked.persistence.sqlite;

import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.Recipe;
import cooked.objects.UnitType;
import cooked.persistence.testerinterfaces.IRecipeTableTester;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;


public class RecipeDBTest 
{
    private RecipeDB recipeDB;
    private Connection connection;

    @BeforeEach
    public void setUp() throws Exception
    {
        connection = DriverManager.getConnection("jdbc:sqlite::memory:");
        connection.setAutoCommit(false);

        SchemaInitializer.initializeSchema(connection);

        recipeDB = new RecipeDB(connection); 
        IRecipeTableTester.setUp();

        addTestRecipes();
    }

    @AfterEach
    public void tearDown() throws Exception 
    {
        if (connection != null && !connection.isClosed()) 
        {
            if (!connection.getAutoCommit())
            {
                connection.rollback();
            }
            connection.close();
        }
    }

    @Test
    public void testAddRecipe()
    {
        IRecipeTableTester.testAddRecipe(recipeDB);
    }

    @Test
    public void testGetRecipesContaining()
    {
        IRecipeTableTester.testGetRecipesContaining(recipeDB);
    }

    @Test
    public void testRemoveRecipe()
    {
        IRecipeTableTester.testRecipeRemove(recipeDB);
    }

    @Test
    public void testGetAllUserRecipes()
    {
        IRecipeTableTester.testGetAllUserRecipes(recipeDB);
    }

    @Test
    public void testfindRecipesByIngredients()
    {
        IRecipeTableTester.testfindRecipesByIngredients(recipeDB);    
    }

    // added test recipes
    private void addTestRecipes()
    {
        Ingredient ingredient = new Ingredient("Tuna", UnitType.fromString("can"));
        PantryItem pantryItem = new PantryItem(ingredient, 1);
        boolean isUserOwned = false;
        ArrayList<PantryItem> pantry = new ArrayList<>();
        pantry.add(pantryItem);

        recipeDB.addRecipe(new Recipe("Can of Tuna!", "Delicious treat", "Open can!",isUserOwned, pantry));
        recipeDB.addRecipe(new Recipe("Tuna Salad", "A healthy fishy meal", "Open can!", isUserOwned, pantry));
        recipeDB.addRecipe(new Recipe("Fish Tacos", "Tacos, if they only had fish", "Open can!",isUserOwned, pantry));
        recipeDB.addRecipe(new Recipe("Almost Sardines", "Kinda sus", "Open can!", isUserOwned, pantry));
    }
}