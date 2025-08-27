package cooked.presentation.myrecipe;

import javax.swing.*;

import cooked.logic.listhelpers.ListFormatter;
import cooked.logic.recipe.RecipeController;
import cooked.objects.Recipe;
import cooked.presentation.popupmanager.PopupCreation;
import cooked.presentation.popupmanager.PopupsDisplay;

import java.awt.*;
import java.util.Arrays;

public class RecipeDetailsViewer 
{
    private static final Font FONT_STYLE = new Font("SansSerif", Font.PLAIN, 16);

    /*
     * This method handles the functionality of the view popup.
     */
    public static void showRecipeDetails(RecipeController recipeLogic, Recipe recipe, Component parent)
    {
        JPanel panel = createRecipeDetailsPanel(recipeLogic, recipe, parent); 
        JButton recipeMadeButton = createMadeButton(recipeLogic, recipe, parent);
        JButton closeButton = createCloseButton(recipeLogic, recipe, parent);

        PopupsDisplay.displayDialogPopup(Arrays.asList(recipeMadeButton, closeButton).toArray(), parent, panel, "View Recipe");
    }

    private static JPanel createRecipeDetailsPanel(RecipeController recipeLogic, Recipe recipe, Component parent)
    {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int POPUP_WIDTH = (int)(screen.width * 0.35);
        final int POPUP_HEIGHT = (int)(screen.height * 0.7);
        final int COLUMNS = 1;
        final int VIRTICAL_GAP = 10;
        final int HORIZONTAL_GAP = 5;

        JLabel nameLabel = new JLabel("Name: " + recipe.getName());
        JLabel descLabel = new JLabel("Description: ");
        JScrollPane descBox = convertToJScrollPane(recipe.getDescription());
        JLabel instructLabel = new JLabel("Instructions:");
        JScrollPane instructBox = convertToJScrollPane(recipe.getInstructions());
        JLabel ingLabel = new JLabel("Ingredients: ");
        JScrollPane ingList = convertToJScrollPane(ListFormatter.getIngredientListLabel(recipe.getIngredients()));
        int rows = 7;

        JPanel panel = PopupCreation.createPopupPanel(new GridLayout(rows, COLUMNS, VIRTICAL_GAP, HORIZONTAL_GAP), Arrays.asList(nameLabel, descLabel, descBox, instructLabel, instructBox, ingLabel, ingList));
        panel.setPreferredSize(new Dimension(POPUP_WIDTH, POPUP_HEIGHT));

        return panel; 
    }

    private static JButton createMadeButton(RecipeController recipeLogic, Recipe recipe, Component parent)
    {
        JButton recipeMadeButton = new JButton("Recipe Made");
        recipeMadeButton.addActionListener(e -> RecipeDetailsPopupHandler.handleRecipePopupResult(recipeLogic, recipe, parent, recipeMadeButton));

        return recipeMadeButton; 
    }

    private static JButton createCloseButton(RecipeController recipeLogic, Recipe recipe, Component parent)
    {
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> SwingUtilities.getWindowAncestor(closeButton).dispose());

        return closeButton; 
    }

    /*
     * Helper method to build a scrollable text box for a string
     */
    private static JScrollPane convertToJScrollPane(String input)
    {
        JTextArea textBox = new JTextArea();
        textBox.setEditable(false);
        textBox.setFont(FONT_STYLE);
        textBox.setMargin(new Insets(10, 10, 10, 10));
        textBox.setLineWrap(true);
        textBox.setCaretColor(Color.WHITE);
        textBox.setWrapStyleWord(true);
        textBox.setText(input);
        JScrollPane scrollPane = new JScrollPane(textBox);
        return scrollPane;
    }
}
