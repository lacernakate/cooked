package cooked.logic;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.BeforeEach;

import cooked.exceptions.NullException;
import cooked.exceptions.NullOrEmptyException;
import cooked.logic.pantry.PantryController;
import cooked.logic.recipe.RecipeController;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.Recipe;
import cooked.objects.UnitType;
import cooked.persistence.IRecipeTable;
import cooked.persistence.stub.IngredientStub;
import cooked.persistence.stub.PantryItemStub;
import cooked.persistence.stub.RecipeStub;

public class RecipeControllerTest {
    IRecipeTable recipeTable;
    RecipeController recipeController;
    PantryController pantryController;

    Ingredient ingredient1, ingredient2;
    PantryItem item1, item2;
    List <PantryItem> ingredients;
    Recipe recipe1, recipe2, recipe3;

    @BeforeEach
    public void initialize()
    {
        recipeTable = new RecipeStub(false);
        
        ingredients = new ArrayList <PantryItem>();
        ingredient1 = new Ingredient("Dragonfruit", UnitType.fromString("cup"));
        ingredient2 = new Ingredient("Spam", UnitType.fromString("can"));

        item1 = new PantryItem(ingredient1, 2);
        item2 = new PantryItem(ingredient2, 4);
        ingredients.add(item1);
        ingredients.add(item2);

        String name = "spamalicious";
        String description = "something here";
        String instruction = "something here";
        recipe1 = new Recipe(name, description, instruction, true, ingredients);
        recipe2 = new Recipe("nothing", description, instruction,true, ingredients);
        recipe3 = new Recipe("not nothing", description, instruction,true, ingredients);

        recipeTable.addRecipe(recipe1);
        recipeTable.addRecipe(recipe2);
        pantryController = new PantryController(new IngredientStub(true), new PantryItemStub(false)); // This will be replaced with a pantry controller with some ingredient and pantry item tables when testing is added 
        recipeController = new RecipeController(recipeTable, pantryController);
    }

    @Test
    public void testConstructors()
    {
        assertThrows(NullException.class, () -> new RecipeController(null, pantryController));
        assertThrows(NullException.class, () -> new RecipeController(recipeTable, null));

        assertDoesNotThrow(() -> new RecipeController(recipeTable, pantryController));
    }

    @Test
    public void testGetRecipesContaining()
    {
        assertThrows(NullOrEmptyException.class, () -> recipeController.getUserRecipesContaining(null));

        List <Recipe> newRecipes = recipeController.getUserRecipesContaining("spamalicious");
        assertNotNull(newRecipes);
        assertTrue(newRecipes.size() == 1);
    }

    @Test
    public void testGetAllUserRecipes()
    {
        List <Recipe> newRecipes = recipeController.getAllUserRecipes();
        Recipe currRecipe =  newRecipes.get(0);
        assertNotNull(newRecipes);
        assertTrue(currRecipe.getName().equals(recipe1.getName()));
        

        currRecipe =  newRecipes.get(1);
        assertNotNull(currRecipe);
        assertTrue(currRecipe.getName().equals(recipe2.getName()));

        assertTrue(newRecipes.size() == 2);
    }

    @Test
    public void testGetRecipeByName()
    {
        assertThrows(NullOrEmptyException.class, () -> recipeController.getRecipeByName(null));
        assertThrows(NullOrEmptyException.class, () -> recipeController.getRecipeByName(""));

        Recipe myRecipe = recipeController.getRecipeByName("nothing");
        assertTrue(myRecipe.getName().equals(recipe2.getName()));
    }

    @Test
    public void testHandleNewRecipe()
    {
        assertThrows(NullOrEmptyException.class, () -> recipeController.handleNewRecipe(new Recipe(null,"test1","test2",true,ingredients)));
        assertThrows(NullOrEmptyException.class, () -> recipeController.handleNewRecipe(new Recipe("test1",null,"test2",true,ingredients)));
        assertThrows(NullOrEmptyException.class, () -> recipeController.handleNewRecipe(new Recipe("test2","test1",null,true,ingredients)));

        assertDoesNotThrow(() -> recipeController.handleNewRecipe(new Recipe("test1", "test2","test3", true, ingredients)));
    }

    @Test
    public void testHandleDeleteRecipe()
    {
        assertThrows(NullException.class, () -> recipeController.handleDeleteRecipe(null));
        assertThrows(NullException.class, () -> recipeController.handleDeleteRecipe(recipe3));
        
        assertDoesNotThrow(() -> recipeController.handleDeleteRecipe(recipe2));
    }
}
