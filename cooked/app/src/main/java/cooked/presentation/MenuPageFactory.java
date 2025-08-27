package cooked.presentation;

import cooked.logic.ingredientsearch.IngredientSearchController;
import cooked.logic.pantry.PantryController;
import cooked.logic.recipe.RecipeController;
import cooked.presentation.addrecipe.AddRecipe;
import cooked.presentation.ingredientsearch.IngredientSearch;
import cooked.presentation.myrecipe.MyRecipes;
import cooked.presentation.pantry.Pantry;

public class MenuPageFactory 
{
    private PantryController pantryLogic;
    private RecipeController recipeLogic;
    private IngredientSearchController ingredientSearchLogic; 

    public MenuPageFactory(PantryController pantryLogic, RecipeController recipeLogic, IngredientSearchController ingredientSearchLogic)
    {
        this.pantryLogic = pantryLogic;
        this.recipeLogic = recipeLogic;
        this.ingredientSearchLogic = ingredientSearchLogic;
    }

    public MenuPage createMenuPage(String pageName)
    {
        MenuPage page; 

        if (pageName.equals(Pantry.PAGE_NAME))
            page = new Pantry(pantryLogic);
        else if (pageName.equals(IngredientSearch.PAGE_NAME))
            page = new IngredientSearch(ingredientSearchLogic, recipeLogic);
        else if (pageName.equals(MyRecipes.PAGE_NAME))
            page = new MyRecipes(recipeLogic);
        else
            page = new AddRecipe(pantryLogic, recipeLogic);

        return page; 
    }
}
