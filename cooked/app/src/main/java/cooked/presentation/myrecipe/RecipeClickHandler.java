package cooked.presentation.myrecipe;

import javax.swing.JTextField;

import cooked.logic.recipe.RecipeController;
import cooked.objects.Recipe;
import cooked.presentation.interfaces.*;

public class RecipeClickHandler implements IDropdownClickHandler<Recipe>
{
    private final RecipeController recipeLogic;
    private final MyRecipes recipeView;
    private final JTextField searchField; 

    public RecipeClickHandler(RecipeController recipeLogic, MyRecipes recipeView, JTextField searchField) 
    {
        this.recipeLogic = recipeLogic;
        this.recipeView = recipeView;
        this.searchField = searchField; 
    }

    @Override
    public void onClick(Recipe recipe) 
    {
        searchField.setText("");        
        searchField.transferFocus();
        RecipeDetailsViewer.showRecipeDetails(recipeLogic, recipe, recipeView.getPanel());
    }
}
