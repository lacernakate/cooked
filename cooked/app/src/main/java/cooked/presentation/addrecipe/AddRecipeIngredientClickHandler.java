package cooked.presentation.addrecipe;

import cooked.exceptions.DuplicateItemException;
import cooked.exceptions.NegativeNumberException;
import cooked.persistence.Validate;
import cooked.logic.listhelpers.ListModifier;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.presentation.popupmanager.PopupCreation;
import cooked.presentation.popupmanager.PopupsDisplay;
import cooked.presentation.interfaces.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Handles click actions on ingredient dropdown items for AddRecipe page.
 */
public class AddRecipeIngredientClickHandler implements IDropdownClickHandler<Ingredient> 
{
    private final AddRecipe recipeView;
    private final ArrayList<PantryItem> ingredientList;
    private final JTextField searchField; 

    public AddRecipeIngredientClickHandler(AddRecipe recipeView, ArrayList<PantryItem> ingredientList, JTextField searchField) 
    {
        this.recipeView = recipeView;
        this.ingredientList = ingredientList;
        this.searchField = searchField; 
    }

    @Override
    public void onClick(Ingredient ingredient) 
    {
        searchField.setText("");        
        searchField.transferFocus();
        try 
        {
            Validate.isDuplicate(ingredientList, ingredient, "Duplicate Item!");
        }
        catch (DuplicateItemException exception)
        {
            showDuplicatePopup(ingredient);
            return;
        }

        JTextField inputField = new JTextField();
        JLabel inputLabel = new JLabel("Enter quantity for " + ingredient.getName() + " in " + ingredient.getUnifOfMeasurement() + "(s):");
        JPanel panel = PopupCreation.createPopupPanel(new GridLayout(2, 1, 5, 5), 
                        Arrays.asList(inputLabel, inputField));

        PopupsDisplay.displayInputPopup(null, panel, "Add Ingredient", e -> handleOnClickConfirmation(inputField, inputLabel, ingredient));
    }

    /*
     * Handles the case where the user presses "Ok" on the onClick popup
     */
    private void handleOnClickConfirmation(JTextField inputField, JLabel inputLabel, Ingredient ingredient)
    {
        boolean valid = false;
        while (!valid) 
        {
            String input = inputField.getText().trim();
            
            try 
            {
                double quantity = Double.parseDouble(input);

                ListModifier.addPantryItem(ingredientList, new PantryItem(ingredient, quantity));
                SwingUtilities.invokeLater(recipeView::refresh);
                valid = true;
            } 
            catch (NumberFormatException ex) 
            {
                showInputError(inputLabel, inputField, "Please enter a valid number.");
            } 
            catch (NegativeNumberException ex) 
            {
                showInputError(inputLabel, inputField, ex.getMessage());
            }
        }
    }

    /*
     * Duplicate popup for a duplicate ingredient.
     */
    private void showDuplicatePopup(Ingredient ingredient) 
    {
        JLabel errorLabel = new JLabel("Duplicate input!");
        JLabel errorMessage = new JLabel("Ingredient '" + ingredient.getName() + "' already added to the recipe.");
        errorLabel.setForeground(Color.RED);
        JPanel panel = PopupCreation.createPopupPanel(new GridLayout(2, 1, 5, 5), 
                        Arrays.asList(errorLabel, errorMessage));
        PopupsDisplay.displayInputPopup(null, panel, "Warning!", e -> SwingUtilities.getWindowAncestor(errorLabel).dispose());
    }

    /**
     * Error popup for the invalid input. 
     */
    private void showInputError(JLabel inputLabel, JTextField inputField, String errorMsg) 
    {
        JLabel errorLabel = new JLabel(errorMsg);
        errorLabel.setForeground(Color.RED);
        JPanel panel = PopupCreation.createPopupPanel(new GridLayout(3, 1, 5, 5), 
                        Arrays.asList(inputLabel, errorLabel, inputField));
        PopupsDisplay.displayInputPopup(null, panel, "Invalid Input", e -> SwingUtilities.getWindowAncestor(errorLabel).dispose());
    }
}

