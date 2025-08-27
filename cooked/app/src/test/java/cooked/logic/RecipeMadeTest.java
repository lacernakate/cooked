package cooked.logic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.BeforeEach;

import cooked.exceptions.InsufficientAmountException;
import cooked.logic.pantry.PantryController;
import cooked.logic.recipe.RecipeController;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.Recipe;
import cooked.objects.UnitType;
import cooked.persistence.IRecipeTable;

public class RecipeMadeTest {
    IRecipeTable recipePersistenceMock;
    RecipeController recipeController;
    PantryController pantryController;

    Ingredient ingredient1, ingredient2;
    PantryItem dragonfruit, tuna, mockItem;
    List <PantryItem> ingredients;
    Recipe recipe;

    @BeforeEach
    public void initialize()
    {
        recipePersistenceMock = mock(IRecipeTable.class);
        pantryController = mock(PantryController.class);
        recipeController = new RecipeController(recipePersistenceMock, pantryController);

        ingredients = new ArrayList <PantryItem>();
        ingredient1 = new Ingredient("Dragonfruit", UnitType.fromString("cup"));
        ingredient2 = new Ingredient("Tuna", UnitType.fromString("can"));

        dragonfruit = new PantryItem(ingredient1, 2.0);
        when(pantryController.getPantryItem("Dragonfruit")).thenReturn(dragonfruit);

        tuna = new PantryItem(ingredient2, 3);
        when(pantryController.getPantryItem("Tuna")).thenReturn(tuna);

        ingredients.add(dragonfruit);
        recipe = new Recipe("recipe", "blah", "blah blah", true, ingredients);

        mockItem = mock(PantryItem.class);

        when(mockItem.getIngredientName()).thenReturn("Dragonfruit");
        when(pantryController.getPantryItem("Dragonfruit")).thenReturn(mockItem);
    }

    @Test
    public void testInvalidPantryItem()
    {
        ingredients.add(tuna);

        recipe = new Recipe("recipe", "blah", "blah blah", true, ingredients);

        //Mock will return and say that tuna item in pantry has smaller amount than in recipe list
        PantryItem smallTuna = mock(PantryItem.class);
        when(smallTuna.getAmountOfUnits()).thenReturn(2.0);
        when(pantryController.getPantryItem("Tuna")).thenReturn(smallTuna);

        //throw error because pantry doesn't have enough of an ingredient
        assertThrows(InsufficientAmountException.class,() -> recipeController.removeIngredientsFromPantry(recipe));

        // Nothing should be called if item not in pantry or invalid amount
        verify(pantryController, never()).editPantryItemQuantity(anyString(), anyString());
        verify(pantryController, never()).removePantryItem(anyString());
    }

    @Test
    public void testForceRemoveIngredientsFromPantry_editQuantity() 
    {
        when(pantryController.isItemInPantry("Dragonfruit")).thenReturn(true);
        when(mockItem.getAmountOfUnits()).thenReturn(5.0);
        recipeController.forceRemoveIngredientsFromPantry(recipe);

        // Should subtract and edit quantity to 3.0
        verify(pantryController).editPantryItemQuantity("Dragonfruit", "3.0");
        verify(pantryController, never()).removePantryItem(anyString());
    }

    @Test
    public void testForceRemoveIngredientsFromPantry_removeItem()
    {
        PantryItem pantryItem = new PantryItem(ingredient1, 1.0); //less in pantry than in recipe

        when(pantryController.isItemInPantry("Dragonfruit")).thenReturn(true);
        when(pantryController.getPantryItem("Dragonfruit")).thenReturn(pantryItem);

        recipeController.forceRemoveIngredientsFromPantry(recipe);

        verify(pantryController).removePantryItem("Dragonfruit");
        verify(pantryController, never()).editPantryItemQuantity(anyString(), anyString());
    }
}