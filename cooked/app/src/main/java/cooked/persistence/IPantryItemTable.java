package cooked.persistence;

import java.util.List;

import cooked.objects.PantryItem;

public interface IPantryItemTable 
{
    /**
     * Returns an immutable list of all the PantryItems in the pantry 
     */
    List<PantryItem> getAllPantryItems();

    /**
     * Returns PantryItem with the given name, returns null if PantryItem doesn't exist
     */
    PantryItem getPantryItem(String name);

    /**
     * Checks whether PantryItem with the given name exists in the pantry
     */
    boolean hasPantryItem(String name);

    /**
     * Adds PantryItem in the pantry
     */
    void addPantryItem(PantryItem pantryItem);

    /**
     * Removes PantryItem in the pantry
     */
    void removePantryItem(String name);

    /**
     * Edits PantryItem's quantity in the pantry
     */
    void editPantryItemQuantity(String name, double amount);
}
