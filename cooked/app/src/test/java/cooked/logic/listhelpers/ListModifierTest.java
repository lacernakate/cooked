package cooked.logic.listhelpers;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import cooked.exceptions.NegativeNumberException;
import cooked.exceptions.NullException;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.UnitType;

public class ListModifierTest
{
    @Test
    public void getIngredientListLabel()
    {
        Ingredient ingredient = new Ingredient("Spam", UnitType.can);
        PantryItem item = new PantryItem(ingredient, 1);
        PantryItem badItem = new PantryItem(ingredient, -1);
        List<PantryItem> list = new ArrayList<PantryItem>();

        // Try invalid inputs
        assertThrows(NullException.class, () -> ListModifier.addPantryItem(null, item));
        assertThrows(NullException.class, () -> ListModifier.addPantryItem(list, null));
        assertThrows(NegativeNumberException.class, () -> ListModifier.addPantryItem(list, badItem));

        // Try a valid input
        assertDoesNotThrow(() -> ListModifier.addPantryItem(list, item));
        assert(!list.isEmpty());
    }
}
