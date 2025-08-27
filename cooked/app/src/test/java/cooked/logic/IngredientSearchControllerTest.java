package cooked.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import cooked.exceptions.NullException;

import cooked.persistence.IIngredientTable;
import cooked.persistence.IRecipeTable;
import cooked.exceptions.ItemNotFoundException;
import cooked.logic.ingredientsearch.IngredientSearchController;
import cooked.objects.*;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

public class IngredientSearchControllerTest 
{
    IngredientSearchController ingredientSearchController; 
    IIngredientTable ingredientTableMock;
    IRecipeTable recipeTableMock;

    Ingredient ingredient1, ingredient2, ingredient3, ingredient4, ingredient5, ingredient6; 
    Recipe recipe1, recipe2, recipe3; 

    List<PantryItem> ingredientList1, ingredientList2; 

    final int TEST_AMOUNT_OF_UNITS = 5; 
    final String TEST_INGREDIENT_NOT_FOUND = "Cheese"; 

    @BeforeEach
    public void initialize()
    {
        ingredientTableMock = mock(IIngredientTable.class);
        recipeTableMock = mock(IRecipeTable.class); 

        ingredient1 = new Ingredient("Flour", UnitType.fromString("cup"));
        ingredient2 = new Ingredient("Milk", UnitType.fromString("cup"));
        ingredient3 = new Ingredient("Egg", UnitType.fromString("large"));

        ingredientList1 = new ArrayList<PantryItem>(); 
        ingredientList1.add(new PantryItem(ingredient1, TEST_AMOUNT_OF_UNITS)); 
        ingredientList1.add(new PantryItem(ingredient2, TEST_AMOUNT_OF_UNITS)); 
        ingredientList1.add(new PantryItem(ingredient3, TEST_AMOUNT_OF_UNITS)); 

        ingredient4 = new Ingredient("Lettuce", UnitType.fromString("g"));
        ingredient5 = new Ingredient("Cucumber", UnitType.fromString("g"));
        ingredient6 = new Ingredient("Ranch", UnitType.fromString("tbsp"));

        ingredientList2 = new ArrayList<PantryItem>(); 
        ingredientList2.add(new PantryItem(ingredient3, TEST_AMOUNT_OF_UNITS));
        ingredientList2.add(new PantryItem(ingredient4, TEST_AMOUNT_OF_UNITS)); 
        ingredientList2.add(new PantryItem(ingredient5, TEST_AMOUNT_OF_UNITS)); 
        ingredientList2.add(new PantryItem(ingredient6, TEST_AMOUNT_OF_UNITS)); 

        ingredientTableMock.addIngredient(ingredient1);
        ingredientTableMock.addIngredient(ingredient2);
        ingredientTableMock.addIngredient(ingredient3);
        ingredientTableMock.addIngredient(ingredient4);
        ingredientTableMock.addIngredient(ingredient5);
        ingredientTableMock.addIngredient(ingredient6);

        recipe1 = new Recipe("Pancakes", "Easy and yummy breakfast!", "Mix and cook on skillet.", true, ingredientList1); 
        recipe2 = new Recipe("Egg Salad", "Simple lunch!", "Toss ingredients and serve!", true, ingredientList2); 
    
        recipeTableMock.addRecipe(recipe1);
        recipeTableMock.addRecipe(recipe2);

        ingredientSearchController = new IngredientSearchController(ingredientTableMock, recipeTableMock); 
    }

    @Test
    public void testConstructors()
    {
        assertThrows(NullException.class, () -> new IngredientSearchController(ingredientTableMock, null));
        assertThrows(NullException.class, () -> new IngredientSearchController(null, recipeTableMock));

        assertDoesNotThrow(() -> new IngredientSearchController(ingredientTableMock, recipeTableMock));
    }

    @Test
    public void testGetRecipesContaining()
    {
        List<Recipe> recipeList = new ArrayList<Recipe>(); 

        // Check for invalid parameters
        assertThrows(NullException.class, () -> ingredientSearchController.getRecipesContaining(null));

        // Case 1: Given ingredient is not in any recipe
        List<String> noIngredients = List.of(TEST_INGREDIENT_NOT_FOUND);
        when(recipeTableMock.findRecipesByIngredients(noIngredients)).thenThrow(new ItemNotFoundException("No recipes found"));
        assertThrows(ItemNotFoundException.class, () -> ingredientSearchController.getRecipesContaining(noIngredients));

        // Case 2: Not all of the given ingredients are in any recipe
        List<String> partialMatch = List.of(TEST_INGREDIENT_NOT_FOUND, "Flour");
        when(recipeTableMock.findRecipesByIngredients(partialMatch)).thenThrow(new ItemNotFoundException("No recipes found"));
        assertThrows(ItemNotFoundException.class, () -> ingredientSearchController.getRecipesContaining(partialMatch));
        
        // Case 3: Given ingredients are in only one of the recipes
        List<String> oneMatch = List.of("Flour", "Milk");
        when(recipeTableMock.findRecipesByIngredients(oneMatch)).thenReturn(List.of(recipe1));
        recipeList = ingredientSearchController.getRecipesContaining(oneMatch); 
        assertEquals(1, recipeList.size());
        assertEquals("Pancakes", recipeList.get(0).getName());

        // Case 4: Given ingredient is in both the recipes 
        List<String> twoMatches = List.of("Egg");
        when(recipeTableMock.findRecipesByIngredients(twoMatches)).thenReturn(List.of(recipe1, recipe2));
        recipeList = ingredientSearchController.getRecipesContaining(twoMatches); 
        assertEquals(2, recipeList.size());
        
        // Check that the ordering is right (ordered increasingly by the number of ingredients required)
        Recipe firstRecipe = recipeList.get(0); 
        Recipe secondRecipe = recipeList.get(1); 
        assertEquals("Pancakes", firstRecipe.getName()); 
        assertEquals("Egg Salad", secondRecipe.getName()); 
    }

    @Test
    public void testGetIngredientsContaining()
    {
        List<Ingredient> allIngredients = List.of(ingredient1, ingredient2, ingredient3, ingredient4, ingredient5, ingredient6);
        List<Ingredient> ingredientList; 

        // Check for invalid parameters
        assertThrows(NullException.class, () -> ingredientSearchController.getIngredientsContaining(null));

        // Case 1: Given ingredient name does not exist
        when(ingredientTableMock.getIngredientsContaining(TEST_INGREDIENT_NOT_FOUND)).thenReturn(List.of());
        ingredientList = ingredientSearchController.getIngredientsContaining(TEST_INGREDIENT_NOT_FOUND); 
        assertEquals(0, ingredientList.size());

        // Case 2: Given ingredient name matches one 
        when(ingredientTableMock.getIngredientsContaining("Flour")).thenReturn(List.of(ingredient1));
        ingredientList = ingredientSearchController.getIngredientsContaining("Flour"); 
        assertEquals(1, ingredientList.size()); 

        // Case 3: Given ingredient name matches multiple 
        when(ingredientTableMock.getIngredientsContaining("U")).thenReturn(List.of(ingredient1, ingredient5, ingredient6));
        ingredientList = ingredientSearchController.getIngredientsContaining("U"); 
        assertEquals(3, ingredientList.size());
       
        // Case 4: Given ingredient name is empty 
        when(ingredientTableMock.getIngredientsContaining("")).thenReturn(allIngredients);
        ingredientList = ingredientSearchController.getIngredientsContaining(""); 
        assertEquals(6, ingredientList.size()); // Outputs all of the ingredients 
    }
}
