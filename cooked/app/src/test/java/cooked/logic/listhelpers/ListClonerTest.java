package cooked.logic.listhelpers;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.UnitType;

public class ListClonerTest
{
    @Test
    public void clonePantryItemListTest()
    {
        // Giving a null list should return null, an empty list should give an empty list
        assertNull(ListCloner.clone(null));
        assertTrue(ListCloner.clone(new ArrayList<PantryItem>()).isEmpty());

        List<PantryItem> unmodifiableList = new ArrayList<>();
        unmodifiableList.add(new PantryItem(new Ingredient("Spam", UnitType.can), 1));
        unmodifiableList = Collections.unmodifiableList(unmodifiableList);

        // Check that we can get a copy of an unmodifable list
        assertTrue(ListCloner.clone(unmodifiableList).get(0).getIngredientName().equals("Spam"));
    }
}