package cooked.persistence.testerinterfaces;

import cooked.exceptions.ItemActionFailedException;
import cooked.objects.*;
import cooked.persistence.IPantryItemTable;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

public class IPantryItemTableTester 
{
    private static Ingredient ingredient1;
    private static Ingredient ingredient2;
    private static PantryItem pantryItem1; 
    private static PantryItem pantryItem2; 

    private static PantryItem returnPantryItem; 
    private static Ingredient returnIngredient; 

    private static String invalidPantryItemName = "DoesNotExist";
    private static int testAmountOfUnits = 5; 
    private static int newTestAmountOfUnits = 10; 


    public static void setUp()
    {
        ingredient1 = new Ingredient("Yogurt", UnitType.fromString("cup"));
        ingredient2 = new Ingredient("Garlic", UnitType.fromString("clove"));
        
        pantryItem1 = new PantryItem(ingredient1, testAmountOfUnits);
        pantryItem2 = new PantryItem(ingredient2, testAmountOfUnits);
    }
    
    public static void testAddPantryItem(IPantryItemTable pantryItemTable)
    {
        // valid
        assertDoesNotThrow(() -> {pantryItemTable.addPantryItem(pantryItem1);});;

        // invalid
        assertThrows(ItemActionFailedException.class, () -> {pantryItemTable.addPantryItem(pantryItem1);});
    }

    public static void testGetPantryItem(IPantryItemTable pantryItemTable)
    {
        // valid
        pantryItemTable.addPantryItem(pantryItem1);

        returnPantryItem = pantryItemTable.getPantryItem("Yogurt"); 
        returnIngredient = returnPantryItem.getIngredient(); 

        assertNotNull(returnPantryItem); 
        assertEquals(ingredient1.getName(), returnIngredient.getName());
        assertEquals(testAmountOfUnits, returnPantryItem.getAmountOfUnits(), 0);  
        
        // invalid
        assertNull(pantryItemTable.getPantryItem(invalidPantryItemName));
    }

    public static void testGetAllPantryItems(IPantryItemTable pantryItemTable)
    {
        List<PantryItem> list = pantryItemTable.getAllPantryItems(); 

        // The size of the list should be 5 (based on the number of test ingredients added in pantryItemTable.java)
        int expectedCount = 5; 
        assertEquals(expectedCount, list.size()); 

        // Adding a new pantryItem should increase the size of the list 
        pantryItemTable.addPantryItem(pantryItem2);
        list = pantryItemTable.getAllPantryItems();
        assertEquals(expectedCount + 1, list.size()); 
    }

    public static void testHasPantryItem(IPantryItemTable pantryItemTable)
    {
        pantryItemTable.addPantryItem(pantryItem1);

        assertEquals(true, pantryItemTable.hasPantryItem(ingredient1.getName()));
        assertEquals(false, pantryItemTable.hasPantryItem(invalidPantryItemName));
    }

    public static void testEditPantryItemQuantity(IPantryItemTable pantryItemTable)
    {
        String ingredientName = ingredient1.getName(); 
        pantryItemTable.addPantryItem(pantryItem1);

        // Before editing the quantity 
        returnPantryItem = pantryItemTable.getPantryItem(ingredientName); 
        assertEquals(testAmountOfUnits, returnPantryItem.getAmountOfUnits(), 0);

        // After editing the quantity
        pantryItemTable.editPantryItemQuantity(ingredientName, newTestAmountOfUnits); 
        returnPantryItem = pantryItemTable.getPantryItem(ingredientName); 
        assertEquals(newTestAmountOfUnits, returnPantryItem.getAmountOfUnits(), 0);

        // Invalid (pantryItem does not exist in the pantry)
        assertThrows(ItemActionFailedException.class, () -> {pantryItemTable.editPantryItemQuantity(invalidPantryItemName, newTestAmountOfUnits);});
    }

    public static void testRemovePantryItem(IPantryItemTable pantryItemTable)
    {
        String ingredientName = ingredient1.getName();

        // Valid case: Add and then remove the pantry item
        pantryItemTable.addPantryItem(pantryItem1);
        returnPantryItem = pantryItemTable.getPantryItem(ingredientName);
        assertNotNull(returnPantryItem);

        assertThrows(ItemActionFailedException.class, () -> {pantryItemTable.removePantryItem("Doesn't Exist");;});

        pantryItemTable.removePantryItem(ingredientName);
        assertNull(pantryItemTable.getPantryItem(ingredientName));
    }
}
