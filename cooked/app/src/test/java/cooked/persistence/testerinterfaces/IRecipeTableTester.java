package cooked.persistence.testerinterfaces;

import cooked.exceptions.ItemActionFailedException;
import cooked.exceptions.NullException;
import cooked.exceptions.NullOrEmptyException;
import cooked.objects.*;
import cooked.persistence.IRecipeTable;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

public class IRecipeTableTester 
{
    private static Ingredient ingredient1;
    private static Ingredient ingredient2;
    private static PantryItem pantryItem1; 
    private static PantryItem pantryItem2; 
    private static List<PantryItem> pantryList, pantryList2;
    private static Recipe recipe1, recipe2, recipe3, errorRecipe;

    private static Recipe returnRecipe; 
    private static List<Recipe> returnRecipeList; 

    private static String invalidRecipeName = "DoesNotExist";
    private static String nameSubstring = "Par";
    private static int testAmountOfUnits = 10;

    public static void setUp()
    {        
        ingredient1 = new Ingredient("Yogurt", UnitType.fromString("cup"));
        ingredient2 = new Ingredient("Blueberries", UnitType.fromString("cup"));
        
        pantryItem1 = new PantryItem(ingredient1, testAmountOfUnits);
        pantryItem2 = new PantryItem(ingredient2, testAmountOfUnits);

        pantryList = new ArrayList<PantryItem>();
        pantryList2 = new ArrayList<PantryItem>();

        pantryList.add(pantryItem1);
        pantryList.add(pantryItem2);
        pantryList2.add(pantryItem1);

        recipe1 = new Recipe("Parfait", "Healthy treat", "Combine yogurt and berries",true, pantryList);
        recipe2 = new Recipe("Yougurt Parfait", "Healthy treat", "Combine yogurt and berries", true, pantryList);
        recipe3 = new Recipe("Not your ordinaty parfait", "Healthy treat", "Combine yogurt and berries", true, pantryList2);
    }
    
    public static void testAddRecipe(IRecipeTable recipeTable)
    {
        // valid
        assertDoesNotThrow(() -> {recipeTable.addRecipe(recipe1);});

        // invalid
        assertThrows(NullException.class, () -> {recipeTable.addRecipe(null);});
        errorRecipe = new Recipe("Parfait", "Description", "Instructions", true, pantryList);
        assertThrows(ItemActionFailedException.class, () -> {recipeTable.addRecipe(errorRecipe);});
        errorRecipe = new Recipe(null, "Description", "instructions", true, pantryList);
        assertThrows(ItemActionFailedException.class, () -> {recipeTable.addRecipe(errorRecipe);});
    }

    public static void testGetRecipesContaining(IRecipeTable recipeTable)
    {
        // valid 
        assertDoesNotThrow(() -> {recipeTable.getUserRecipesContaining(nameSubstring);});

        recipeTable.addRecipe(recipe1);
        returnRecipeList = recipeTable.getUserRecipesContaining(nameSubstring);
        
        assertNotNull(returnRecipeList); 
        assertFalse(returnRecipeList.isEmpty()); 

        returnRecipe = returnRecipeList.get(0);
        assertEquals(recipe1.getName(), returnRecipe.getName());

        // invalid
        assertThrows(NullOrEmptyException.class, () -> {recipeTable.getUserRecipesContaining(null);});
        assertThrows(NullOrEmptyException.class, () -> {recipeTable.getUserRecipesContaining("");});
    }  
    
    public static void testRecipeRemove(IRecipeTable recipeTable)
    {
        //Add recipe before removal
        recipeTable.addRecipe(recipe1);
        returnRecipeList = recipeTable.getUserRecipesContaining(nameSubstring);
        returnRecipe = returnRecipeList.get(0);
        assertNotNull(returnRecipe);

        //Removing recipe
        recipeTable.removeRecipe(recipe1);
        returnRecipeList = recipeTable.getUserRecipesContaining(nameSubstring);
        assertTrue(returnRecipeList.size() == 0);

        // invalid (recipe does not exist)
        Recipe invalidRecipe = new Recipe(invalidRecipeName, invalidRecipeName, invalidRecipeName, true, pantryList);
        assertThrows(ItemActionFailedException.class, () -> {recipeTable.removeRecipe(invalidRecipe);;});

        // invalid (recipe is null)
        assertThrows(NullException.class, () -> {recipeTable.removeRecipe(null);});
    }  

    public static void testGetAllUserRecipes(IRecipeTable recipeTable)
    {
        List<Recipe> list = recipeTable.getAllUserRecipes(); 

        int expectedCount = 0; 
        assertEquals(expectedCount, list.size());

        // Adding a new pantryItem should increase the size of the list 
        recipeTable.addRecipe(recipe1);
        list = recipeTable.getAllUserRecipes();
        assertEquals(expectedCount + 1, list.size()); 
    }

    public static void testfindRecipesByIngredients(IRecipeTable recipeTable)
    {   
        List<String> list = new ArrayList<>();
        recipeTable.addRecipe(recipe2);
        recipeTable.addRecipe(recipe3);
        list.add(ingredient1.getName());
        int count = 2;

        // tests that we get back the right recipe given the ingredients.
        List<Recipe> recipes = recipeTable.findRecipesByIngredients(list);
        assertEquals(count, recipes.size());

        // tests that we get recipes in ascending order
        assertEquals(1, recipes.get(0).getIngredients().size());
        assertEquals(2, recipes.get(1).getIngredients().size());

        // tests that recipes with only requested ingredients and more are returned
        recipeTable.addRecipe(recipe1);
        list.add(ingredient2.getName());

        recipes = recipeTable.findRecipesByIngredients(list);
        assertEquals(count, recipes.size());
    }
}
