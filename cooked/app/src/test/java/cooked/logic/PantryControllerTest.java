package cooked.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import cooked.persistence.IIngredientTable;
import cooked.persistence.IPantryItemTable;
import cooked.persistence.stub.IngredientStub;
import cooked.persistence.stub.PantryItemStub;
import cooked.exceptions.ConditionNotMetException;
import cooked.exceptions.ItemAlreadyExistsException;
import cooked.exceptions.NegativeNumberException;
import cooked.exceptions.NullException;
import cooked.exceptions.NullOrEmptyException;
import cooked.logic.pantry.PantryController;
import cooked.objects.*;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

public class PantryControllerTest 
{
    PantryController pantryController;
    IIngredientTable ingredientTable;
    IPantryItemTable pantryItemTable;

    Ingredient ingredient1, ingredient2, ingredient3;
    PantryItem pantryItem1, pantryItem2, pantryItem3;

    @BeforeEach
    public void initialize()
    {
        ingredientTable = new IngredientStub(false);

        // Note some ingredients for tests
        ingredient1 = new Ingredient("Dragonfruit", UnitType.fromString("cup"));
        ingredient2 = new Ingredient("Spam", UnitType.fromString("can"));
        ingredient3 = new Ingredient("Sunflower Oil", UnitType.fromString("ml"));
        ingredientTable.addIngredient(ingredient1);
        ingredientTable.addIngredient(ingredient2);
        ingredientTable.addIngredient(ingredient3);

        pantryItemTable = new PantryItemStub(false);

        // Put some of the ingredients in our pantry
        pantryItem1 = new PantryItem(ingredient1, 2);
        pantryItem2 = new PantryItem(ingredient2, 5);
        pantryItem3 = new PantryItem(ingredient3, 200); // Not added to pantryItemTable
        pantryItemTable.addPantryItem(pantryItem1);
        pantryItemTable.addPantryItem(pantryItem2);

        pantryController = new PantryController(ingredientTable, pantryItemTable);
    }

    @Test
    public void testConstructors()
    {
        assertThrows(NullException.class, () -> new PantryController(ingredientTable, null));
        assertThrows(NullException.class, () -> new PantryController(null, pantryItemTable));

        assertDoesNotThrow(() -> new PantryController(ingredientTable, pantryItemTable));
    }

    @Test
    public void testGetIngredientsContaining()
    {
        List<Ingredient> ingredientList;
        Ingredient currIngredient;

        // Check for invalid parameters
        assertThrows(NullException.class, () -> pantryController.getIngredientsContaining(null));
        
        // Look for a non-existant substring
        ingredientList = pantryController.getIngredientsContaining("Jackfruit");

        assertTrue(ingredientList.size() == 0);

        // Look for a substring that appears once (and is not a proper substring)
        ingredientList = pantryController.getIngredientsContaining("Dragonfruit");
        currIngredient = ingredientList.getFirst();
        
        assertNotNull(ingredientTable.getIngredientsContaining("").getFirst());
        assertNotNull(currIngredient);
        assertTrue(ingredientList.size() == 1);

        // Look for a substring that appears twice
        ingredientList = pantryController.getIngredientsContaining("S");

        currIngredient = ingredientList.getFirst();
        assertNotNull(currIngredient);
        currIngredient = ingredientList.get(1);
        assertNotNull(currIngredient);
        assertTrue(ingredientList.size() == 2);
    }

    @Test
    public void testAddToPantry()
    {
        // Test invalid parameters
        assertThrows(NullException.class, () -> pantryController.addToPantry(new PantryItem(null, 1)));
        assertThrows(ItemAlreadyExistsException.class, () -> pantryController.addToPantry(new PantryItem(ingredient1, 1))); // Already in pantry
        assertThrows(ConditionNotMetException.class, () -> pantryController.addToPantry(new PantryItem(ingredient3, 0))); // Quantity cannot be 0 nor negative
        assertThrows(NegativeNumberException.class, () -> pantryController.addToPantry(new PantryItem(ingredient3, -1)));

        // Test that a given item actually gets added to the pantry
        assertDoesNotThrow(() -> pantryController.addToPantry(new PantryItem(ingredient3, 10)));
        assertTrue(pantryItemTable.hasPantryItem(ingredient3.getName()));
    }

    @Test
    public void testGetAllPantryItems()
    {
        PantryItem currPantryItem;
        String currName;
        double currUnits;

        // Test that we can get all of the current pantry, modify the returned class, and still get the current pantry back
        List<PantryItem> returnedPantryItemList = pantryController.getAllPantryItems();

        // Note that the order of the list doesn't matter; just that the correct elements are in there
        currPantryItem = returnedPantryItemList.getFirst();
        currName = currPantryItem.getIngredient().getName();
        currUnits = currPantryItem.getAmountOfUnits();
        assertTrue(currName.equals(ingredient1.getName()) || currName.equals(ingredient2.getName()));
        assertTrue(currUnits == pantryItem1.getAmountOfUnits() || currUnits == pantryItem2.getAmountOfUnits());
        currPantryItem = returnedPantryItemList.get(1);
        currName = currPantryItem.getIngredient().getName();
        currUnits = currPantryItem.getAmountOfUnits();
        assertTrue(currName.equals(ingredient1.getName()) || currName.equals(ingredient2.getName()));
        assertTrue(currUnits == pantryItem1.getAmountOfUnits() || currUnits == pantryItem2.getAmountOfUnits());
        assertTrue(returnedPantryItemList.size() == 2);
    }

    @Test
    public void testEditPantryItemQuantity()
    {
        List<PantryItem> newPantryItemList;

        // Test invalid parameters
        assertThrows(NullException.class, () -> pantryController.editPantryItemQuantity(null, "1"));
        assertThrows(NegativeNumberException.class, () -> pantryController.editPantryItemQuantity(ingredient1.getName(), "-1"));
        assertThrows(ConditionNotMetException.class, () -> pantryController.editPantryItemQuantity(ingredient3.getName(), "1")); // Not in pantry

        // Test setting a non-0 value - Note that order of list doesn't matter, so we have to check both positions
        assertDoesNotThrow(() -> pantryController.editPantryItemQuantity(ingredient1.getName(), "1"));
        newPantryItemList = pantryController.getAllPantryItems();
        assertTrue(newPantryItemList.getFirst().getAmountOfUnits() == 1 || newPantryItemList.get(1).getAmountOfUnits() == 1);
    }

    @Test
    public void testGetPantryItem()
    {
        // Test for invalid parameters
        assertThrows(NullException.class, () -> pantryController.getPantryItem(null));
        assertThrows(ConditionNotMetException.class, () -> pantryController.getPantryItem(ingredient3.getName())); // Not in pantry

        // Test valid case
        PantryItem returnedItem = pantryController.getPantryItem(ingredient1.getName());
        assertTrue(ingredient1.getName().equals(returnedItem.getIngredient().getName()));
        assertTrue(pantryItem1.getAmountOfUnits() == returnedItem.getAmountOfUnits());
    }

    @Test
    public void testIsItemInPantry()
    {
        // Test for invalid parameters
        assertThrows( NullOrEmptyException.class, () -> pantryController.isItemInPantry(null));

        // Test for something that is and isn't in the pantry
        assertTrue(pantryController.isItemInPantry(ingredient1.getName()));
        assertFalse(pantryController.isItemInPantry(ingredient3.getName()));
    }
}