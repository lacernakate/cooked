package cooked.logic.recipe;

import java.util.List;

import cooked.persistence.IRecipeTable;
import cooked.Strings;
import cooked.exceptions.InsufficientAmountException;
import cooked.exceptions.NullException;
import cooked.persistence.Validate;
import cooked.logic.pantry.PantryController;
import cooked.objects.PantryItem;
import cooked.objects.Recipe;

public class RecipeController
{
    private IRecipeTable recipeTable;
    private PantryController pantryLogic;

    public RecipeController(IRecipeTable recipeTable, PantryController pantryLogic)
    {
        Validate.notNull(recipeTable, Strings.recipeTableNull);
        Validate.notNull(pantryLogic, Strings.pantryItemTableNull); 

        this.recipeTable = recipeTable;
        this.pantryLogic = pantryLogic;
    }  

    /*
     * Gets recipes whos name's contain <name> and returns an immutable list of them
     */
    public List<Recipe> getUserRecipesContaining(String name)
    {
        Validate.notNullOrEmpty(name, Strings.recipeNameNullOrEmpty);
        return fetchUserRecipesByName(name);
    }

    public Recipe getRecipeByName(String name)
    {
        Validate.notNullOrEmpty(name, Strings.recipeNameNullOrEmpty);
        return recipeTable.getRecipe(name);
    }

    public List<Recipe> getAllUserRecipes()
    {
        return recipeTable.getAllUserRecipes();
    }

    public void handleNewRecipe(Recipe newRecipe)
    {
        Validate.notNullOrEmpty(newRecipe.getName(), Strings.recipeNameNullOrEmpty);
        Validate.notNullOrEmpty(newRecipe.getDescription(), Strings.recipeDescriptionNullOrEmpty);
        Validate.notNullOrEmpty(newRecipe.getInstructions(), Strings.recipeInstructionsNullOrEmpty);
        Validate.notNull(newRecipe.getIngredients(), Strings.ingredientListNull);

        saveRecipeToDatabase(newRecipe);
    }

    public void handleDeleteRecipe(Recipe toDelete)
    {
        Validate.notNull(toDelete, Strings.recipeNull);
        Validate.notNull(recipeTable.getRecipe(toDelete.getName()), Strings.nonExistingRecipe);

        recipeTable.removeRecipe(toDelete);
    }

    public void removeIngredientsFromPantry(Recipe made)
    {
        checkIngredientsAreInPantry(made);
        forceRemoveIngredientsFromPantry(made);
    }

    public void forceRemoveIngredientsFromPantry(Recipe made)
    {
        Validate.notNullOrEmpty(made.getName(), Strings.recipeNameNullOrEmpty);
        Validate.notNullOrEmpty(made.getDescription(), Strings.recipeDescriptionNullOrEmpty);
        Validate.notNullOrEmpty(made.getInstructions(), Strings.recipeInstructionsNullOrEmpty);
        Validate.notNull(made.getIngredients(), Strings.ingredientListNull);
        
        List<PantryItem> recipeIngredients = made.getIngredients();
        PantryItem curr = null;
        double newAmount = 0;

        for (PantryItem currIngredient : recipeIngredients)
        {
            if (pantryLogic.isItemInPantry(currIngredient.getIngredientName()))
            {
                curr = pantryLogic.getPantryItem(currIngredient.getIngredientName());

                if (curr.getAmountOfUnits() > currIngredient.getAmountOfUnits())
                {
                    newAmount = curr.getAmountOfUnits() - currIngredient.getAmountOfUnits();
                    pantryLogic.editPantryItemQuantity(curr.getIngredientName(), Double.toString(newAmount));                } 
                else 
                    pantryLogic.removePantryItem(currIngredient.getIngredientName());   
            }
        }
    }

    private void checkIngredientsAreInPantry(Recipe check)
    {
        Validate.notNullOrEmpty(check.getName(), Strings.recipeNameNullOrEmpty);
        Validate.notNullOrEmpty(check.getDescription(), Strings.recipeDescriptionNullOrEmpty);
        Validate.notNullOrEmpty(check.getInstructions(), Strings.recipeInstructionsNullOrEmpty);
        Validate.notNull(check.getIngredients(), Strings.ingredientListNull);

        List<PantryItem> recipeIngredients = check.getIngredients();
        PantryItem curr = null;

        for (int i = 0; i < recipeIngredients.size(); i++)
        {
            curr = pantryLogic.getPantryItem(recipeIngredients.get(i).getIngredientName());
            if (curr == null)
                throw new NullException(Strings.nonExistingIngredientInList);

            if (curr.getAmountOfUnits() < recipeIngredients.get(i).getAmountOfUnits())
                throw new InsufficientAmountException(Strings.notEnoughIngredient);
        }
    }

    private List<Recipe> fetchUserRecipesByName(String name)
    {
        return recipeTable.getUserRecipesContaining(name);
    }

    private void saveRecipeToDatabase(Recipe newRecipe)
    {
        recipeTable.addRecipe(newRecipe);
    }


}
