package cooked.logic.listhelpers;

import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.UnitType;

public class ListFormatterTest
{
    @Test
    public void getIngredientListLabel()
    {
        PantryItem item = new PantryItem(new Ingredient("Spam", UnitType.can), 1);
        List<PantryItem> ingredientList = new ArrayList<PantryItem>();
        ingredientList.add(item);
        assertTrue(ListFormatter.getIngredientListLabel(ingredientList).equals("Spam: 1.0 can\n"));
    }
}
