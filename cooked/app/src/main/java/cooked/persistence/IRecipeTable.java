package cooked.persistence;

import java.util.List;

import cooked.objects.Recipe;

public interface IRecipeTable 
{
    /**
     *  This will return a recipe with exact name
     */
    Recipe getRecipe(String name); 

    /**
     * Returns an immutable list of all recipes that contain the substring entered in the parameter 
     */
    List<Recipe> getUserRecipesContaining(String name);

    /**
     * Returns an immutable list of all recipes in database
     */
    List<Recipe> getAllUserRecipes();

    /**
     * Adds the inputted Recipe into our RecipeTable database
     */
    void addRecipe(Recipe recipe);
    
    /*
     * Removes the inputted Recipe from our RecipeTable database
     */
    void removeRecipe(Recipe recipe);

    /*
     * Returns an immutable list of all recipes that contain all of the ingredients in <requiredIngredients>
     */
    List<Recipe> findRecipesByIngredients(List<String> requiredIngredients);
}
