package cooked.persistence;

import java.util.List;

import cooked.objects.Ingredient;

public interface IIngredientTable 
{
    /**
     * Returns an immutable list of all ingredients in ingredient table that contain entered ingredientName 
     */
    List<Ingredient> getIngredientsContaining(String ingredientName);

    /**
     * Returns Ingredient with the given name, returns null if ingredient doesn't exist
     */
    Ingredient getIngredient(String name);

    /**
     * Adds an ingredient to the table if it doesn't already exist
     */
    void addIngredient(Ingredient ingredient);
}
