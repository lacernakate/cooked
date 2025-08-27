package cooked.persistence.testerinterfaces;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import cooked.exceptions.ItemAlreadyExistsException;
import cooked.exceptions.NullException;
import cooked.objects.Ingredient;
import cooked.objects.UnitType;
import cooked.persistence.IIngredientTable;

public class IIngredientTableTester
{
    public static void testAddIngredient(IIngredientTable ingredientTable) 
    {
        Ingredient ingredientOne = new Ingredient("Cherry", UnitType.fromString("cup"));
        Ingredient ingredientTwo = new Ingredient("Cherry", UnitType.fromString("cup"));

        Ingredient returnIngredient;

        ingredientTable.addIngredient(ingredientOne);
        returnIngredient = ingredientTable.getIngredient("Cherry");
        assertEquals(ingredientOne.getName(), returnIngredient.getName());
        assertEquals(ingredientOne.getUnifOfMeasurement(), returnIngredient.getUnifOfMeasurement());
        
        assertThrows(NullException.class, () -> {ingredientTable.addIngredient(null);});
        assertThrows(ItemAlreadyExistsException.class, () -> {ingredientTable.addIngredient(ingredientTwo);}); // Already added
    }

    public static void testGetIngredient(IIngredientTable ingredientTable)
    {
        Ingredient ingredientOne = new Ingredient("Cherry", UnitType.fromString("cup"));
        Ingredient ingredientTwo = new Ingredient("Almonds", UnitType.fromString("cup"));
        Ingredient ingredientThree = new Ingredient("Spinach", UnitType.fromString("cup"));

        Ingredient returnIngredient;

        ingredientTable.addIngredient(ingredientOne);
        ingredientTable.addIngredient(ingredientTwo);
        ingredientTable.addIngredient(ingredientThree);

        returnIngredient = ingredientTable.getIngredient("Cherry");

        assertNotNull(returnIngredient);
        assertEquals(ingredientOne.getName(), returnIngredient.getName());
        assertEquals(ingredientOne.getUnifOfMeasurement(), returnIngredient.getUnifOfMeasurement());

        returnIngredient = ingredientTable.getIngredient("Pineapple");
        assertNull(returnIngredient);
    }

    public static void testGetIngredientsContaining(IIngredientTable ingredientTable) 
    {
        Ingredient ingredientOne = new Ingredient("Potato", UnitType.fromString("large"));
        Ingredient ingredientTwo = new Ingredient("Red potatos", UnitType.fromString("large"));
        Ingredient ingredientThree = new Ingredient("xxxpotatoesxxxx", UnitType.fromString("large"));
        Ingredient ingredientFour = new Ingredient("nothing to see here", UnitType.fromString("ounces"));

        ingredientTable.addIngredient(ingredientOne);
        ingredientTable.addIngredient(ingredientTwo);
        ingredientTable.addIngredient(ingredientThree);
        ingredientTable.addIngredient(ingredientFour);

        List<Ingredient> returnIngredients;
        Ingredient ingredient;

        returnIngredients = ingredientTable.getIngredientsContaining("Potato");
        assertNotNull(returnIngredients);

        ingredient = returnIngredients.getFirst();
        assertNotNull(ingredient);
        ingredient = returnIngredients.get(1);
        assertNotNull(ingredient);
        ingredient = returnIngredients.get(2);
        assertNotNull(ingredient);

        assertTrue(returnIngredients.size() == 3);
    }
}
