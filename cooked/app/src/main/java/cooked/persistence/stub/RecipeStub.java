package cooked.persistence.stub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import cooked.Strings;
import cooked.exceptions.ItemAlreadyExistsException;
import cooked.exceptions.ItemDoesNotExistException;
import cooked.exceptions.ItemActionFailedException;
import cooked.exceptions.NullException;
import cooked.exceptions.NullOrEmptyException;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.Recipe;
import cooked.objects.UnitType;
import cooked.persistence.IRecipeTable;

public class RecipeStub implements IRecipeTable
{
    private Map<String, Recipe> recipes;

    public RecipeStub(boolean addTestRecipes)
    {
        confirmCreation();
        if (addTestRecipes)
            addTestRecipes();
    }

    /*
     * Returns an immutable list of all recipes that contain the substring entered in the parameter 
     */
    public List<Recipe> getUserRecipesContaining(String name) 
    {
        if (name == null || name.isEmpty())
            throw new NullOrEmptyException(Strings.cannotSearch + Strings.recipeNameNullOrEmpty);

        ArrayList<Recipe> list = new ArrayList<Recipe>();

        for (String key : recipes.keySet()) 
        {
            if (key.toLowerCase().contains(name.toLowerCase()) && recipes.get(key).getIsUserOwned() == true)
                list.add(recipes.get(key));
        }
        return Collections.unmodifiableList(list);
    }

    /**
     * Returns an immutable list of all recipes in database
     */
    public List<Recipe> getAllUserRecipes()
    {
        ArrayList<Recipe> list = new ArrayList<Recipe>(); 
        for (Recipe item : recipes.values()) 
        {
            if(item.getIsUserOwned())
                list.add(item); 
        }
        return Collections.unmodifiableList(list); 
    }

    /**
     * Adds the inputted Recipe into our RecipeTable database
     */
    public void addRecipe(Recipe recipe)
    {
        confirmCreation();
        Recipe newRecipe = null;

        if (recipe == null)
            throw new NullException(Strings.cannotAdd + Strings.recipeNull);

        if (recipe.getName() == null)
            throw new NullException(Strings.cannotAdd + Strings.recipeNameNullOrEmpty);

        if (recipes.containsKey(recipe.getName()))
            throw new ItemAlreadyExistsException(Strings.cannotAdd + Strings.recipeExists);
        
        newRecipe = new Recipe(recipe.getName(), recipe.getDescription(), recipe.getInstructions(), recipe.getIsUserOwned(), recipe.getIngredients());
        recipes.put(newRecipe.getName(), newRecipe);
    }
    
    /**
     * Removes the inputted Recipe from our RecipeTable database
     */
    public void removeRecipe(Recipe recipe)
    {
        if(recipe == null)
            throw new NullException(Strings.cannotRemove + Strings.recipeNull);
        
        String recipeToRemove = recipe.getName(); 

        if(!(recipes.containsKey(recipeToRemove)))
            throw new ItemDoesNotExistException(Strings.cannotRemove + Strings.nonExistingRecipeInList);
        
       recipes.remove(recipeToRemove); 
    }

    public List<Recipe> findRecipesByIngredients(List<String> requiredIngredients)
    {
        List<Recipe> result = new ArrayList<>();

        for (Recipe recipe : recipes.values())
        {
            Set<String> recipeIngredients = recipe.getIngredients()
                .stream()
                .map(pantryItem -> pantryItem.getIngredientName())
                .collect(Collectors.toSet());

            if (recipeIngredients.containsAll(requiredIngredients))
            {
                result.add(recipe);
                // so we want to order by the ingredient count
                // get the ingredient count for each recipe
                // and then sort the recipe based on those counts
            }
        }

        if (result.isEmpty())
            throw new ItemActionFailedException(Strings.noFoundRecipes);
        result.sort(Comparator.comparingInt(r -> r.getIngredients().size()));

        return Collections.unmodifiableList(result);
    }

    public Recipe getRecipe(String name) 
    {
        if (name == null || name.isEmpty())
            throw new NullException(Strings.recipeNameNullOrEmpty);

        Recipe recipe = recipes.get(name); 
        return recipe; 
    }
    
    private void confirmCreation() 
    {
        if (recipes == null) 
            recipes = new HashMap<>();
    }

    private void addTestRecipes() 
    {
        Ingredient ingredient = new Ingredient("Tuna", UnitType.fromString("can"));
        PantryItem pantryItem = new PantryItem(ingredient, 1);
        ArrayList<PantryItem> pantry = new ArrayList<PantryItem>();
        pantry.add(pantryItem);
        final boolean isUserOwned = false;

        addRecipe(new Recipe("Can of Tuna!", "Delicious treat", "Open can!",isUserOwned, pantry));
        addRecipe(new Recipe("Tuna Salad", "A healthy fishy meal", "Open can!",isUserOwned, pantry));
        addRecipe(new Recipe("Fish Tacos", "Tacos, if they only had fish", "Open can!",isUserOwned, pantry));
        addRecipe(new Recipe("Almost Sardines", "Kinda sus", "Open can!", isUserOwned, pantry));
    }
}
