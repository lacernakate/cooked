package cooked.persistence;

import java.util.List;

import cooked.exceptions.*;
import cooked.logic.pantry.PantryController;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;

public class Validate {
    public static void notNullOrEmpty(String str, String message)
    {
        if (str == null || str.strip().isEmpty())
            throw new NullOrEmptyException(message);
    }

    public static void notNull(Object obj, String message)
    {
        if (obj == null)
            throw new NullException(message);
    }

    public static void condition(boolean condition, String message)
    {
        if (!condition)
            throw new ConditionNotMetException(message);
    }

    public static void notNegative(double number, String message)
    {
        if (number < 0)
            throw new NegativeNumberException(message);
    }

    public static void notZero(double number, String message)
    {
        if (number == 0)
            throw new ZeroNumberException(message);
    }

    public static void isNumber(String number, String message)
    {
        try
        {
            Double.parseDouble(number);
        }
        catch (NumberFormatException e)
        {
            throw new InvalidNumberFormatException(message);
        }
    }

    /**
     * This method checks if there is any duplicate in the ingredient list for a recipe
     */
    public static void isDuplicate(List<PantryItem> ingredientList, Ingredient ingredient, String message) 
    {
        if (ingredientList.stream()
            .anyMatch(item -> item.getIngredient().getName().equalsIgnoreCase(ingredient.getName())))
            throw new DuplicateItemException(message);
    }

    @SuppressWarnings("rawtypes") // Allow us to make this work for any list, irregardless of type
    public static void isEmptyList(List list, String message)
    {
        if (!list.isEmpty())
            throw new EmptyListException(message);
    }

    public static void isNotInPantry(PantryController pantryLogic, String name, String message)
    {
        if (pantryLogic.isItemInPantry(name))
            throw new NotInListException(message);
    }
} 
