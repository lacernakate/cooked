package cooked.presentation.myrecipe;

import javax.swing.*;

import cooked.Strings;
import cooked.exceptions.ItemActionFailedException;
import cooked.logic.recipe.RecipeController;
import cooked.objects.Recipe;
import cooked.presentation.popupmanager.MadeRecipePopups;

import java.awt.*;

public class RecipeDetailsPopupHandler
{
    /*
     * Handles the result from the recipe popup
     */
    public static void handleRecipePopupResult(RecipeController recipeLogic, Recipe recipe, Component parent, Component localParent)
    {
        // Remove local parent popup
        SwingUtilities.getWindowAncestor(localParent).dispose();
        
        // Ask the user if they really want to remove the ingredients
        JButton yesButton = new JButton(Strings.yes);
        yesButton.addActionListener(e -> handleRecipePopupResultYesOption(recipeLogic, recipe, parent, yesButton));
        JButton noButton = new JButton(Strings.no);
        noButton.addActionListener(e -> handleshowRecipeDetailsFromPopup(recipeLogic, recipe, parent, noButton));
        MadeRecipePopups.displayMadeConfirmationPopup(parent, yesButton, noButton);
    }

    private static void handleRecipePopupResultYesOption(RecipeController recipeLogic, Recipe recipe, Component parent, Component localParent)
    {
        // Remove local parent popup
        SwingUtilities.getWindowAncestor(localParent).dispose();

        // Try to remove ingredients
        try
        {
            recipeLogic.removeIngredientsFromPantry(recipe);
        }
        catch (ItemActionFailedException ex)
        {
            JButton yesButton = new JButton(Strings.yes);
            yesButton.addActionListener(e -> recipeLogic.forceRemoveIngredientsFromPantry(recipe));
            yesButton.addActionListener(e -> SwingUtilities.getWindowAncestor(yesButton).dispose());
            JButton noButton = new JButton(Strings.no);
            noButton.addActionListener(e -> handleshowRecipeDetailsFromPopup(recipeLogic, recipe, parent, noButton));
            MadeRecipePopups.displayInsufficientQuantityPopup(parent, yesButton, noButton);
        }
    }

    /*
     * Removes the current popup, then calls showRecipeDetails
     */
    private static void handleshowRecipeDetailsFromPopup(RecipeController recipeLogic, Recipe recipe, Component parent, Component localParent)
    {
        // Remove local parent popup
        SwingUtilities.getWindowAncestor(localParent).dispose();

        RecipeDetailsViewer.showRecipeDetails(recipeLogic, recipe, parent);
    }
}
