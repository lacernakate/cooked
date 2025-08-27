package cooked.presentation.pantry;

import javax.swing.*;
import java.awt.*;

import cooked.logic.pantry.PantryController;
import cooked.objects.PantryItem;
import cooked.presentation.MenuPage;
import cooked.presentation.popupmanager.PopupsDisplay;
import cooked.Strings;
import cooked.exceptions.ItemActionFailedException;
import cooked.logic.*;


public class Pantry extends MenuPage
{
    public static final String PAGE_NAME = "Pantry";
    private static final String PLACEHOLDER = "Add a new ingredient to your Pantry...";

    private final JTextField searchField;
    private final JPanel pantryListPanel;
    private final PantryController pantryLogic;

    public Pantry(PantryController pantryLogic)
    {
        this.pantryLogic = pantryLogic;
        searchField = new JTextField();
        PlaceHolder.initializeText(searchField, PLACEHOLDER);
        PlaceHolder.addBehaviour(searchField, PLACEHOLDER);
        
        pantryListPanel = new JPanel();

        PantryPageSetup.setupLayout(this, searchField, pantryListPanel); 
        PantryPageSetup.renderPantryItems(pantryListPanel, pantryLogic, this);
        
        initializeDropdown();
    }

    private void initializeDropdown()
    {
        JPopupMenu dropdown = new JPopupMenu();
        PantryClickHandler clickHandler = new PantryClickHandler(this, pantryLogic, searchField);
        PantryDropdownHandler searchHandler = new PantryDropdownHandler(pantryLogic, dropdown, clickHandler);
        new DropdownTrigger(searchField, dropdown, searchHandler);
    }

    //refresh the PantryItemPanel. 
    public void refresh() 
    {
        PantryPageSetup.renderPantryItems(pantryListPanel, pantryLogic, this);
    }

    public void handleDuplicateItemPopup(String name) 
    {
        JLabel message = new JLabel(name + " is already in your pantry. You can edit the amount below.");
        GridLayout layout = new GridLayout(2, 1, 10, 10);

        JButton cancelButton = new JButton("Close");
        cancelButton.addActionListener(e -> SwingUtilities.getWindowAncestor(cancelButton).dispose());

        JButton editButton = new JButton("Edit");
        editButton.addActionListener(e -> handleEditPopup(name, editButton));

        JPanel panel = new JPanel(layout);
        panel.add(message);
        PopupsDisplay.displayDialogPopup(new Object[]{cancelButton, editButton}, getPanel(), panel, "Duplicate Item");
    }

    // Edit popup handler when trying duplicate ingredient
    private void handleEditPopup(String ingredientName, Component parentPopup) 
    {
        SwingUtilities.getWindowAncestor(parentPopup).dispose();
        handleEditPopup(ingredientName);
    }

    /*
     * This method handles the functionality of the edit popup.
     */
    void handleEditPopup(String ingredientName) 
    {
        PantryItem itemToUpdate = pantryLogic.getPantryItem(ingredientName);
        double amount = itemToUpdate.getAmountOfUnits();

        JLabel amountLabel = new JLabel("Amount:");
        JTextField amountField = new JTextField(String.valueOf(amount));

        JPanel panel = new JPanel(new GridLayout(1, 2, 5, 5));
        panel.add(amountLabel);
        panel.add(amountField);

        PopupsDisplay.displayInputPopup(getPanel(), panel, Strings.edit + " " + ingredientName,
                e -> updateAmount(ingredientName, amountField.getText()));
    }

    void handleDelete(String ingredientName) 
    {
        pantryLogic.removePantryItem(ingredientName);
        refresh();
    }

    private void updateAmount(String itemToUpdate, String amount) 
    {
        try 
        {
            pantryLogic.editPantryItemQuantity(itemToUpdate, amount);
            refresh();
        }
        catch (ItemActionFailedException e)
        {
            PopupsDisplay.displayErrorPopup(getPanel(), Strings.invalidInput,
                    e.getMessage() + " Please enter a valid number for the amount.");
        }
    }
}
