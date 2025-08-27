package cooked.logic.ingredientsearch;

import java.util.List;

import cooked.Strings;
import cooked.persistence.Validate;

import cooked.objects.Ingredient;
import cooked.objects.Recipe;

import cooked.persistence.IIngredientTable;
import cooked.persistence.IRecipeTable;

public class IngredientSearchController
{
    private IIngredientTable ingredientTable; 
    private IRecipeTable recipeTable;

	public IngredientSearchController(IIngredientTable ingredientTable, IRecipeTable recipeTable)
	{
		Validate.notNull(ingredientTable, Strings.ingredientTableNull + Strings.useDefaultConstructor); 
		Validate.notNull(recipeTable, Strings.recipeTableNull + Strings.useDefaultConstructor); 
		
		// Initialize based on the given parameters
		this.ingredientTable = ingredientTable; 
		this.recipeTable = recipeTable; 
	}

	/*
     * Gets all recipes containing at least all the given ingredients and returns an immutable list of them
     */
	public List<Recipe> getRecipesContaining(List <String> ingredients)
	{
		Validate.notNull(ingredients, Strings.ingredientListNull); 

		return recipeTable.findRecipesByIngredients(ingredients);
	} 

    /*
     * Finds all ingredients containing <name> and returns an immutable list of them
     */
	public List<Ingredient> getIngredientsContaining(String name)
	{
		Validate.notNull(name, Strings.ingredientNameNull); 

		return ingredientTable.getIngredientsContaining(name);
	}
}
