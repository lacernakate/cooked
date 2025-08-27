package cooked.logic.listhelpers;

import java.util.ArrayList;
import java.util.List;

import cooked.objects.PantryItem;

public class ListCloner
{
    /*
     * Clone a list of PantryItems. Does not modify original list
     */
    public static List<PantryItem> clone(List<PantryItem> list)
    {
        List<PantryItem> newList = null;

        if (list != null)
        {
            newList = new ArrayList<PantryItem>();
            for (PantryItem item : list)
            {
                newList.add(item);
            }
        }

        return newList;
    }
}
