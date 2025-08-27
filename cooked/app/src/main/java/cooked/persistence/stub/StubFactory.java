package cooked.persistence.stub;

import cooked.persistence.IIngredientTable;
import cooked.persistence.IPantryItemTable;
import cooked.persistence.IRecipeTable;

public class StubFactory 
{

    public static IIngredientTable createIngredientTable() 
    {
        return new IngredientStub(true); //in memory ingredient persistence
    }

    public static IIngredientTable createIngredientTable(boolean useTestValues) 
    {
        if (useTestValues)
            return new IngredientStub(true); //in memory pantry item persistence
        else
            return new IngredientStub(false);
    }

    public static IPantryItemTable createPantryItemTable() 
    {
        return new PantryItemStub(true); //in memory pantry item persistence
    }

    public static IPantryItemTable createPantryItemTable(boolean useTestValues) 
    {
        if (useTestValues)
            return new PantryItemStub(true); //in memory pantry item persistence
        else
            return new PantryItemStub(false);
    }

    public static IRecipeTable createRecipeTable() 
    {
        return new RecipeStub(true); //in memory recipe persistence
    }

    public static IRecipeTable createRecipeTable(boolean useTestValues) 
    {
        if (useTestValues)
            return new RecipeStub(true); //in memory recipe persistence
        else
            return new RecipeStub(false);
    }
    
}
