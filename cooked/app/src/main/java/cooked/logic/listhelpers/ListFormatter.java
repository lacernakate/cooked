package cooked.logic.listhelpers;

import cooked.objects.PantryItem;

import java.util.List; 

public class ListFormatter 
{

    /*
     * Builds a string for all ingredient names and amounts
     */
    public static String getIngredientListLabel(List<PantryItem> ingredients)
    {
        String list = "";
        for (PantryItem pantryItem : ingredients)
        {
            list += pantryItem.getIngredient().getName() + ": " + pantryItem.getAmountOfUnits() + " " + pantryItem.getIngredient().getUnifOfMeasurement() + "\n";
        }
        return list;
    }
}
