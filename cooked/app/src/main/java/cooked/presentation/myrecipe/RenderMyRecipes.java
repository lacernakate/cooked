package cooked.presentation.myrecipe;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import cooked.Strings;
import cooked.exceptions.EmptyListException;
import cooked.persistence.Validate;
import cooked.objects.Recipe;
import cooked.presentation.render.*;
import cooked.logic.recipe.RecipeController;

public class RenderMyRecipes
{
    public static final String PAGE_NAME = "My Recipes";

    private static final Font FONT_STYLE = new Font("SansSerif", Font.PLAIN, 16);

    private JPanel recipePanel;
    private List<Recipe> recipeList;
    private RecipeController recipeLogic;
    private JPanel parentPanel;

    private final MyRecipesHandler deleteHandler;

    public RenderMyRecipes(JPanel recipePanel, JPanel parentPanel, RecipeController recipeLogic)
    {
        this.recipePanel = recipePanel; 
        this.parentPanel = parentPanel; 
        this.recipeLogic = recipeLogic; 

        this.deleteHandler = new MyRecipesHandler(parentPanel, recipeLogic, this::renderRecipes);
    }

    /**
     * this is a helper method to createRecipePanel and render it. 
     * It also shows the message when someone click the buttons to view or delete. 
     */
    public void renderRecipes() 
    {
        recipePanel.removeAll();
        this.recipeList = recipeLogic.getAllUserRecipes();

        try
        {
            Validate.isEmptyList(recipeList, Strings.listNotEmpty);
            JLabel emptyLabel = new JLabel("No Recipes in your collection to display!");
            emptyLabel.setFont(FONT_STYLE);
            emptyLabel.setForeground(Color.DARK_GRAY);
            recipePanel.add(emptyLabel);
        } 
        catch (EmptyListException exception)
        {
           for (Recipe recipe : recipeList)
           {
                RecipeItemDisplay displayItem = new RecipeItemDisplay(
                    recipe,
                    e -> RecipeDetailsViewer.showRecipeDetails(recipeLogic, recipe, parentPanel),
                    e -> deleteHandler.handleDelete(recipe.getName())
                );
                recipePanel.add(GenericItemRenderer.render(displayItem, FONT_STYLE)); 
           }
        }
        recipePanel.revalidate();
        recipePanel.repaint();
    }
}

