package cooked.presentation.addrecipe;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

import cooked.logic.pantry.PantryController;
import cooked.logic.recipe.RecipeController;
import cooked.Strings;
import cooked.exceptions.*;
import cooked.logic.DropdownTrigger;
import cooked.logic.PlaceHolder;
import cooked.objects.PantryItem;
import cooked.objects.Recipe;
import cooked.presentation.MenuPage;
import cooked.presentation.popupmanager.PopupCreation;
import cooked.presentation.popupmanager.PopupsDisplay;

public class AddRecipe extends MenuPage 
{
    public static final String PAGE_NAME = "Add Recipe";
    private static final String PLACEHOLDER = "Search for Ingredients...";
    private static final boolean IS_USER_OWNED = true;

    private static String nameInput = "";
    private static String descriptionInput = "";
    private static String instructionsInput = "";

    private JTextField searchField;
    private ArrayList<PantryItem> pantryItemList;
    private RecipeController recipeLogic;
    private JTextArea nameArea, descArea, instructionsArea;
    private AddRecipePageSetup pageSetup;

    public AddRecipe(PantryController pantryLogic, RecipeController recipeLogic) 
    {
        this.recipeLogic = recipeLogic;
        this.pantryItemList = new ArrayList<>();
        this.searchField = new JTextField();
        PlaceHolder.initializeText(searchField, PLACEHOLDER);
        PlaceHolder.addBehaviour(searchField, PLACEHOLDER);

        JPopupMenu dropdown = new JPopupMenu();
        AddRecipeIngredientClickHandler clickHandler = new AddRecipeIngredientClickHandler(this, pantryItemList, searchField);
        AddRecipeIngredientDropdownHandler searchHandler = new AddRecipeIngredientDropdownHandler(pantryLogic, dropdown, clickHandler);
        new DropdownTrigger(searchField, dropdown, searchHandler);

        this.pageSetup = new AddRecipePageSetup(this);
        pageSetup.layoutComponents(searchField);
    }

    // Refresh the PantryItemPanel
    public void refresh() 
    {
        pageSetup.renderPantryItems(pantryItemList);
    }

    public void handleAddPopup() 
    {
        try 
        {
            // Getting the user input 
            nameInput = nameArea.getText().strip();
            descriptionInput = descArea.getText().strip();
            instructionsInput = instructionsArea.getText().strip();

            // Adding the new recipe to the recipe list 
            recipeLogic.handleNewRecipe(new Recipe(nameInput, descriptionInput, instructionsInput, IS_USER_OWNED, pantryItemList));
            
            // Clearing the previously filled in text boxes
            nameArea.setText("");
            descArea.setText("");
            instructionsArea.setText("");
            pantryItemList.clear();
            searchField.setText("");

            refresh();
        } 
        catch (NullException | NullOrEmptyException exception) 
        {
            JLabel errorLabel = new JLabel(Strings.invalidInput);
            JLabel errorMessage = new JLabel("Please fill out all fields.");
            errorLabel.setForeground(Color.RED);
            JPanel panel = PopupCreation.createPopupPanel(new GridLayout(2, 1, 5, 5), 
                            Arrays.asList(errorLabel, errorMessage));
            PopupsDisplay.displayInputPopup(null, panel, "Add Ingredient", 
            e -> SwingUtilities.getWindowAncestor(errorLabel).dispose());
        }
    }

    // getter and setters for the text areas on AddRecipe page. 
    public JTextArea getNameArea() { return nameArea; }
    public JTextArea getDescArea() { return descArea; }
    public JTextArea getInstructionsArea() { return instructionsArea; }
    public void setNameArea(JTextArea nameArea) { this.nameArea = nameArea; }
    public void setDescArea(JTextArea descArea) { this.descArea = descArea; }
    public void setInstructionsArea(JTextArea instructionsArea) { this.instructionsArea = instructionsArea; }
    public ArrayList<PantryItem> getPantryItemList() { return pantryItemList; }
}