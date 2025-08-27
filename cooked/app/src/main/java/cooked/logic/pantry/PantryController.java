package cooked.logic.pantry;

import java.util.List;

import cooked.Strings;
import cooked.persistence.Validate;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;

import cooked.persistence.IIngredientTable;
import cooked.persistence.IPantryItemTable;

// Basic (default) implementation of iPantry
public class PantryController
{
    private final int MAX_VALUE = 10000;

    private IIngredientTable ingredientTable;
    private IPantryItemTable pantryItemTable;

    public PantryController(IIngredientTable ingredientTable, IPantryItemTable pantryItemTable)
    {
        Validate.notNull(ingredientTable, Strings.ingredientTableNull + Strings.useDefaultConstructor);
        Validate.notNull(pantryItemTable, Strings.pantryItemTableNull + Strings.useDefaultConstructor);

        // Initialize based on the given parameters
        this.ingredientTable = ingredientTable;
        this.pantryItemTable = pantryItemTable;
    }

    /*
     * Gets ingredients containing <name> and returns an immutable list of them
     */
    public List<Ingredient> getIngredientsContaining(String name)
    {
        Validate.notNull(name, Strings.ingredientListNull);
        Validate.notNull(name, Strings.ingredientNameNull);

        // Get the list of ingredients containing <name> from the database
        return ingredientTable.getIngredientsContaining(name);
    }

    /*
     * Adds <ingredient> into the pantry
     */
    public void addToPantry(PantryItem itemToAdd)
    {
        validatePantryItem(itemToAdd);
        pantryItemTable.addPantryItem(itemToAdd);
    }

    /*
     * Gets all pantry items from the db and returns an immutable list of them
     */
    public List<PantryItem> getAllPantryItems()
    {
        return pantryItemTable.getAllPantryItems();
    }

    /*
     * Set's PantryItem's amount field
     */
    public void editPantryItemQuantity(String name, String amount)
    {
        Validate.notNull(name, Strings.pantryItemNull);
        Validate.isNumber(amount,Strings.nonNumericalPantryItem);
        Validate.notNegative(Double.parseDouble(amount), Strings.negativePantryItem);
        Validate.condition(Double.parseDouble(amount) != 0, Strings.zeroPantryItem);
        Validate.condition(pantryItemTable.hasPantryItem(name), Strings.cannotEdit + Strings.nonExistingPantryItem);
        Validate.condition(Double.parseDouble(amount) < MAX_VALUE, Strings.notEnoughPantryItem(MAX_VALUE));

        pantryItemTable.editPantryItemQuantity(name, Double.parseDouble(amount));
    }

    /*
     * Removes a pantry item from the pantry
     */
    public void removePantryItem(String name)
    {
        Validate.notNull(name, Strings.pantryItemNull);
        Validate.condition(pantryItemTable.hasPantryItem(name), Strings.cannotRemove + Strings.nonExistingPantryItem);

        pantryItemTable.removePantryItem(name);
    }

    /*
     * Gets a pantry item by name (exact name match)
     */
    public PantryItem getPantryItem(String name)
    {
        Validate.notNull(name, Strings.pantryItemNull);
        Validate.condition(pantryItemTable.hasPantryItem(name), Strings.cannotGet + Strings.nonExistingPantryItem);

        return pantryItemTable.getPantryItem(name);
    }

    /*
     * Checks if a pantry item is in the pantry, by name
     */
    public boolean isItemInPantry(String name)
    {
        Validate.notNullOrEmpty(name, Strings.pantryItemNameNullOrEmpty);

        return pantryItemTable.hasPantryItem(name);
    }

    private void validatePantryItem (PantryItem item)
    {
        Validate.notNull(item, Strings.pantryItemNameNull);

        Ingredient ingredient = item.getIngredient();
        double amount = item.getAmountOfUnits();

        Validate.notNull(ingredient, Strings.pantryItemNull);
        Validate.notNull(ingredient.getName(), Strings.pantryItemNull);
        Validate.notNegative(amount, Strings.negativePantryItem);
        Validate.condition(amount != 0, Strings.zeroPantryItem);
        Validate.condition(amount < MAX_VALUE, Strings.notEnoughPantryItem(MAX_VALUE));
    }
}