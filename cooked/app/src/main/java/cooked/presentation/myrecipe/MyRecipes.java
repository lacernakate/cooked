package cooked.presentation.myrecipe;

import javax.swing.*;
import java.awt.*;

import cooked.presentation.MenuPage;
import cooked.presentation.panels.SearchPanel;
import cooked.logic.recipe.RecipeController;
import cooked.logic.*;

/**
 * This class will display the My Recipe Page UI.
 * It includes a search bar and a scrollable list of recipes.
 */
public class MyRecipes extends MenuPage
{
    public static final String PAGE_NAME = "My Recipes";

    private static final String PLACEHOLDER = "Search for Recipes...";

    private JTextField searchField;
    private JPanel recipePanel;
    private RecipeController recipeLogic;
    private RenderMyRecipes render; 


    public MyRecipes(RecipeController recipeLogic)
    {
        this.recipeLogic = recipeLogic;
        searchField = new JTextField();
        PlaceHolder.initializeText(searchField, PLACEHOLDER);
        layoutComponents();
        PlaceHolder.addBehaviour(searchField, PLACEHOLDER);

        JPopupMenu dropdown = new JPopupMenu();

        RecipeClickHandler clickHandler = new RecipeClickHandler(recipeLogic, this, searchField);
        RecipeDropdownHandler searchHandler = new RecipeDropdownHandler(recipeLogic, dropdown, clickHandler);
        new DropdownTrigger(searchField, dropdown, searchHandler);
    }

    /*
     * Re-renders page
     */
    public void refresh() 
    {
        render.renderRecipes();
    }

    /**
     * This method will be creating a panel to show the recipe list
     * @return JScrollPane for displaying the recipe list.
     */
    private JScrollPane createRecipePanel() 
    {
        recipePanel = new JPanel();

        recipePanel.setLayout(new BoxLayout(recipePanel, BoxLayout.Y_AXIS));
        
        render = new RenderMyRecipes(recipePanel, getPanel(), recipeLogic);
        refresh(); 

        JScrollPane scrollPane = new JScrollPane(recipePanel);

        return scrollPane;    
    }

    /**
     * This method will layout both panels on the screen
     */
    private void layoutComponents() 
    {
        final int PANEL_BORDER = 30;
        
        JPanel layout = new JPanel(new BorderLayout(PANEL_BORDER, PANEL_BORDER));
        layout.setBorder(BorderFactory.createEmptyBorder(PANEL_BORDER, PANEL_BORDER, PANEL_BORDER, PANEL_BORDER));

        layout.add(SearchPanel.createSearchPanel(searchField), BorderLayout.NORTH);
        layout.add(createRecipePanel(), BorderLayout.CENTER);

        getPanel().add(layout, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> getPanel().requestFocusInWindow());
    }
}

