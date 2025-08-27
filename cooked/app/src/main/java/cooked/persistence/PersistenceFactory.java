package cooked.persistence;

import java.sql.Connection;
import java.util.List;

import cooked.persistence.sqlite.IngredientDB;
import cooked.persistence.sqlite.PantryItemDB;
import cooked.persistence.sqlite.RecipeDB;

import cooked.persistence.sqlite.SchemaInitializer;
import cooked.persistence.stub.StubFactory;

public class PersistenceFactory 
{
    private static IIngredientTable ingredientPersistence;
    private static IPantryItemTable pantryItemPersistence;
    private static IRecipeTable recipePersistence;

    public static void initialize(PersistenceType type, boolean seed)
    {
        if(ingredientPersistence != null || pantryItemPersistence != null || recipePersistence != null) return;

        switch(type)
        {
            case PROD, TEST -> {
                String dbPath = type == PersistenceType.PROD ? "prod.db" : "test.db";
                try
                {
                    ConnectionController.initialize(dbPath);
                    Connection conn = ConnectionController.get();

                    SchemaInitializer.initializeSchema(conn);
                    
                    // By default, always seed ingredients, but nothing else (these are built-in by us)
                    DatabaseSeeder.seed(conn, List.of("/seed_ingredients.sql"));

                    if (seed)
                    {
                        DatabaseSeeder.seed(conn, List.of(
                            "/seed_pantryItems.sql",
                            "/seed_recipes.sql",
                            "/seed_ingredientInRecipe.sql"
                        ));
                    }

                    // PERSISTENCE CLASSES WILL BE INSTATIATED HERE
                    ingredientPersistence = new IngredientDB(conn);
                    pantryItemPersistence = new PantryItemDB(conn);
                    recipePersistence = new RecipeDB(conn);

                }
                catch (Exception ex)
                {
                    fallBackToStubs(ex.getMessage());
                }
            }
            case STUB -> fallBackToStubs(null);
        }
    }

    /*
     * Allows for using stubs in case of an error, with the message <ex>
     */
    private static void fallBackToStubs(String ex)
    {
        ingredientPersistence = StubFactory.createIngredientTable();
        pantryItemPersistence = StubFactory.createPantryItemTable(false);
        recipePersistence = StubFactory.createRecipeTable();

        if (ex != null)
            System.err.println("Falling back to stubs due to: " + ex);
    }

    public static IIngredientTable getIngredientPersistence()
    {
        return ingredientPersistence;
    }

    public static IPantryItemTable getPantryItemPersistence()
    {
        return pantryItemPersistence;
    }

    public static IRecipeTable getRecipePersistence()
    {
        return recipePersistence;
    }
}
