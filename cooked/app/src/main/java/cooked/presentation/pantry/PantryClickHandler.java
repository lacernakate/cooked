package cooked.presentation.pantry;

import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.presentation.popupmanager.PopupCreation;
import cooked.presentation.popupmanager.PopupsDisplay;

import java.awt.Color;
import java.awt.GridLayout;
import java.util.Arrays;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import cooked.Strings;
import cooked.exceptions.ItemActionFailedException;
import cooked.exceptions.NotInListException;
import cooked.persistence.Validate;
import cooked.logic.pantry.PantryController;
import cooked.presentation.interfaces.*;

public class PantryClickHandler implements IDropdownClickHandler<Ingredient> 
{
    private final Pantry pantryView;
    private final PantryController pantryLogic;
    private final JTextField searchField; 

    public PantryClickHandler(Pantry pantryView, PantryController pantryLogic, JTextField searchField) 
    {
        this.pantryView = pantryView;
        this.pantryLogic = pantryLogic;
        this.searchField = searchField; 
    }

    /**
     * This method will handle the click from search dropdown menu 
     */
    @Override
    public void onClick(Ingredient ingredient) 
    {
        searchField.setText("");        
        searchField.transferFocus();
        try
        {
            handleAddAmount(ingredient);
        }
        catch (NotInListException exception)
        {
            pantryView.handleDuplicateItemPopup(ingredient.getName());
        }
    }

    /**
     * This method will handle only the Amount adding in the Pantry 
     */
    private void handleAddAmount(Ingredient ingredient)
    {   
        Validate.isNotInPantry(pantryLogic, ingredient.getName(), Strings.pantryItemExists);
        JTextField inputField = new JTextField();
        JLabel inputLabel = new JLabel("Enter quantity for " + ingredient.getName() + 
                            " in "+ ingredient.getUnifOfMeasurement() + "(s):");
        JPanel panel = PopupCreation.createPopupPanel(new GridLayout(2, 1, 5, 5), 
                        Arrays.asList(inputLabel, inputField));
        
        PopupsDisplay.displayInputPopup(null, panel, "Add Ingredient", e -> handleAddAmountConfirmation(inputField.getText(), ingredient, inputField, panel, inputLabel));
    }

    /*
     * Handles the case where the user clicks "Ok" in handleAddAmount popup
     */
    private void handleAddAmountConfirmation(String input, Ingredient ingredient, JTextField inputField, JPanel panel, JLabel inputLabel)
    {
        try 
        {
            pantryLogic.addToPantry(new PantryItem(ingredient, Double.parseDouble(input)));
            SwingUtilities.invokeLater(pantryView::refresh);
        } 
        catch (ItemActionFailedException | NumberFormatException ex) 
        {
            handleInvalidAmountError(ingredient, "Invalid input! " + ex.getMessage(), 
            inputField, inputLabel, "Add ingredients");
        }
    }

    /**
     * This method is a helper to show popup when an invalid amount is entered. 
     */
    private void handleInvalidAmountError(Ingredient ingredient, String error, JTextField inputField, 
                                            JLabel inputLabel, String title)
    {
        JLabel errorLabel = new JLabel(error);
        errorLabel.setForeground(Color.RED);

        JPanel panel = PopupCreation.createPopupPanel(new GridLayout(3, 1, 5, 5), 
            Arrays.asList(inputLabel, errorLabel, inputField));
                                        
        PopupsDisplay.displayInputPopup(null, panel, "Add Ingredient",
            e -> handleAddAmountConfirmation(inputField.getText(), ingredient, inputField, panel, inputLabel));
    }
}