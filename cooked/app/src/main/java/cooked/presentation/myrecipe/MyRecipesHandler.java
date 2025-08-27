package cooked.presentation.myrecipe;

import cooked.Strings;
import cooked.objects.Recipe;
import cooked.presentation.popupmanager.PopupCreation;
import cooked.presentation.popupmanager.PopupsDisplay;
import cooked.logic.recipe.RecipeController;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class MyRecipesHandler {

    private final JPanel parentPanel;
    private final RecipeController recipeLogic;
    private final Runnable onDeleteCallback;

    public MyRecipesHandler(JPanel parentPanel, RecipeController recipeLogic, Runnable onDeleteCallback)
    {
        this.parentPanel = parentPanel;
        this.recipeLogic = recipeLogic;
        this.onDeleteCallback = onDeleteCallback; // Allows renderRecipes() to be called once deletion is done 
    }

    /**
     * Displays a popup that asks the user to confirm that they really want to delete a recipe
     */
    public void handleDelete(String recipeName)
    {
        JLabel warning = new JLabel("Are you sure you want to delete " + recipeName + "?");
        JPanel panel = PopupCreation.createPopupPanel(new GridLayout(1, 1, 5, 5), Arrays.asList(warning));
        PopupsDisplay.displayInputPopup(parentPanel, panel, Strings.warning, e -> handleDeleteConfirmation(recipeName));
    }

    /**
     * Handles when user clicks OK from the popup above
     */
    private void handleDeleteConfirmation(String recipeName)
    {
        Recipe itemToDelete = recipeLogic.getRecipeByName(recipeName);
        recipeLogic.handleDeleteRecipe(itemToDelete);
        onDeleteCallback.run();
    }
}
