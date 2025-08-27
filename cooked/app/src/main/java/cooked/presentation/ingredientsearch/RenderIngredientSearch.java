package cooked.presentation.ingredientsearch;

import javax.swing.*;
import java.awt.*;
import java.util.List;


import cooked.exceptions.ItemNotFoundException;
import cooked.logic.ingredientsearch.IngredientSearchController;
import cooked.logic.recipe.RecipeController;
import cooked.objects.Recipe;
import cooked.presentation.myrecipe.RecipeDetailsViewer;
import cooked.presentation.myrecipe.RecipeItemDisplay;
import cooked.presentation.render.*;

public class RenderIngredientSearch
{
    public static final String PAGE_NAME = "Search by Ingredient"; 

    private static final Font FONT_STYLE = new Font("SansSerif", Font.PLAIN, 16);

    private IngredientSearchController searchLogic;
    private RecipeController recipeLogic;
    private JPanel recipePanel;
    private List<Recipe> filteredRecipes;
    private List<String> ingredientTags;

    private JPanel parentPanel;

    public RenderIngredientSearch(JPanel recipePanel, JPanel parentPanel, IngredientSearchController searchLogic, RecipeController recipeLogic, List<String> ingredientTags) 
    {
        this.recipePanel = recipePanel; 
        this.parentPanel = parentPanel;
        this.searchLogic = searchLogic;
        this.recipeLogic = recipeLogic;
        this.ingredientTags = ingredientTags; 
    }

    /**
     * This method will diplay all listed recipes
     */
    public void renderRecipes() 
    {
        recipePanel.removeAll();

        try
        {
            filteredRecipes = searchLogic.getRecipesContaining(ingredientTags);

            for (Recipe recipe : filteredRecipes) 
            {
                RecipeItemDisplay displayItem = new RecipeItemDisplay(recipe, 
                e -> RecipeDetailsViewer.showRecipeDetails(recipeLogic, recipe, parentPanel),
                 null
                );
                recipePanel.add(GenericItemRenderer.render(displayItem, FONT_STYLE));
            }
        }
        catch (ItemNotFoundException ex)
        {
            JLabel emptyLabel = new JLabel("<html> No recipes meet your search criteria! <br> <br> Try removing some ingredients to get more results!");
            emptyLabel.setFont(FONT_STYLE);
            emptyLabel.setForeground(Color.DARK_GRAY);
            recipePanel.add(emptyLabel);
        }
        recipePanel.revalidate();
        recipePanel.repaint();
    }
}
