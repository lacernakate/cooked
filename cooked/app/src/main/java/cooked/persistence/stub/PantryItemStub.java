package cooked.persistence.stub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cooked.Strings;
import cooked.exceptions.ItemAlreadyExistsException;
import cooked.exceptions.ItemDoesNotExistException;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.UnitType;
import cooked.persistence.IPantryItemTable;

public class PantryItemStub implements IPantryItemTable
{
    private Map<String, PantryItem> pantryItems; 

    public PantryItemStub(boolean addTestPantryItems)
    {
        confirmCreation();
        if (addTestPantryItems)
            addTestPantryItems();
    }

    /**
     * Returns an immutable list of all the PantryItems in the pantry 
     */
    public List<PantryItem> getAllPantryItems()
    {
        ArrayList<PantryItem> list = new ArrayList<PantryItem>(); 
        for (PantryItem item : pantryItems.values()) 
        {
            list.add(item); 
        }
        return Collections.unmodifiableList(list); 
    }

    /**
     * Returns PantryItem with the given name, returns null if PantryItem doesn't exist
     */
    public PantryItem getPantryItem(String name)
    {
        if (name == null) 
            return null;
        return pantryItems.get(name.toLowerCase());
    }

    /**
     * Checks whether PantryItem with the given name exists in the pantry
     */
    public boolean hasPantryItem(String name)
    {
        return pantryItems.containsKey(name.toLowerCase());
    }

    /**
     * Adds PantryItem in the pantry
     */
    public void addPantryItem(PantryItem pantryItem)
    {
        String key = pantryItem.getIngredientName().toLowerCase();

        if (pantryItems.containsKey(key))
            throw new ItemAlreadyExistsException(Strings.cannotAdd + Strings.pantryItemExists);

        pantryItems.put(key, pantryItem);
    }


    /**
     * Removes PantryItem in the pantry
     */
    public void removePantryItem(String name)
    {
        if (!hasPantryItem(name))
            throw new ItemDoesNotExistException(Strings.cannotRemove + Strings.nonExistingPantryItemInList);

        pantryItems.remove(name.toLowerCase());
    }

    /**
     * Edits PantryItem's quantity in the pantry
     */
    public void editPantryItemQuantity(String name, double amount)
    {
        if (!hasPantryItem(name))
            throw new ItemDoesNotExistException(Strings.cannotEdit + Strings.nonExistingPantryItemInList);

        PantryItem pantryItem = getPantryItem(name);

        pantryItems.put(name.toLowerCase(), new PantryItem(pantryItem.getIngredient(), amount));
    }

    private void confirmCreation()
    {
        if (pantryItems == null)
            pantryItems = new HashMap<>();
    }


    private void addTestPantryItems()
    {
        Ingredient testIngredient1 = new Ingredient("Milk", UnitType.fromString("cup"));
        Ingredient testIngredient2 = new Ingredient("Honey", UnitType.fromString("tbsp"));
        Ingredient testIngredient3 = new Ingredient("Rice", UnitType.fromString("cup"));
        Ingredient testIngredient4 = new Ingredient("Chicken", UnitType.fromString("g"));
        Ingredient testIngredient5 = new Ingredient("Ground Beef", UnitType.fromString("g"));

        addPantryItem(new PantryItem(testIngredient1, 1));
        addPantryItem(new PantryItem(testIngredient2, 5));
        addPantryItem(new PantryItem(testIngredient3, 4));
        addPantryItem(new PantryItem(testIngredient4, 500));
        addPantryItem(new PantryItem(testIngredient5, 100));
    }
}
