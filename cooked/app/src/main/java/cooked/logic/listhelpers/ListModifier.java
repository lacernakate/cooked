package cooked.logic.listhelpers;

import java.util.List;

import cooked.Strings;
import cooked.exceptions.NegativeNumberException;
import cooked.exceptions.NullException;
import cooked.objects.PantryItem;

/*
 * This class handles any kind of special cases for modifying lists that we want
 */
public class ListModifier
{
    /*
     * Returns a list with the added pantry item if it has a positive quantity (throws an exception otherwise)
     */
    public static void addPantryItem(List<PantryItem> list, PantryItem item)
    {
        if (list == null)
            throw new NullException(Strings.pantryItemListNull);
        if (item == null)
            throw new NullException(Strings.pantryItemNull);
        if (item.getAmountOfUnits() <= 0)
            throw new NegativeNumberException("Quantity must be positive.");
        
        list.add(item);
    }
}
