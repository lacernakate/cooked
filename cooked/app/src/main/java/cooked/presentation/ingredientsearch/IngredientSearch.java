package cooked.presentation.ingredientsearch;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import cooked.logic.*;
import cooked.logic.ingredientsearch.IngredientSearchController;
import cooked.logic.recipe.RecipeController;
import cooked.presentation.MenuPage;
import cooked.presentation.panels.SearchPanel;

public class IngredientSearch extends MenuPage 
{
    public static final String PAGE_NAME = "Search by Ingredient"; 

    private static final Font TITLE_FONT_STYLE = new Font("SansSerif", Font.PLAIN, 24);
    private static final String PLACEHOLDER = "Enter ingredient name...";

    private IngredientSearchController searchLogic;
    private RecipeController recipeLogic;
    private JTextField searchField;
    private JPanel recipePanel;
    private JPanel ingredientTagPanel;
    private List<String> ingredientTags;

    private RenderIngredientSearch renderPage;
    private IngredientSearchTags renderTags; 

    /**
     * This method will initialize the components.
     */
    public IngredientSearch(IngredientSearchController searchLogic, RecipeController recipeLogic) 
    {
        ingredientTags = new ArrayList<String>(); // Start with no ingredient tags searched
        this.searchLogic = searchLogic;
        this.recipeLogic = recipeLogic;
        searchField = new JTextField();
        PlaceHolder.initializeText(searchField, PLACEHOLDER);
        PlaceHolder.addBehaviour(searchField, PLACEHOLDER);

        layoutComponents();
        renderPage.renderRecipes();
        renderTags.renderIngredientTags();
    }

    /**
     * This method will take care of display for search and Recipe panels 
     */
    private void layoutComponents() 
    {
        final int PANEL_BORDER = 30;
        JPanel layout = new JPanel(new BorderLayout(PANEL_BORDER, PANEL_BORDER));
        JPanel upperPanel = new JPanel();
        upperPanel.setLayout(new BoxLayout(upperPanel, BoxLayout.Y_AXIS));
        JPanel lowerPanel = new JPanel();
        lowerPanel.setLayout(new BoxLayout(lowerPanel, BoxLayout.Y_AXIS));
        layout.setBorder(BorderFactory.createEmptyBorder(PANEL_BORDER, PANEL_BORDER, 0, PANEL_BORDER));

        upperPanel.add(SearchPanel.createSearchPanel(searchField));
        upperPanel.add(createIngredientTagsPanel());
        lowerPanel.add(createRecipesTitlePanel());
        lowerPanel.add(createRecipePanel());
        layout.add(upperPanel, BorderLayout.NORTH);
        layout.add(lowerPanel, BorderLayout.CENTER);

        renderPage = new RenderIngredientSearch(recipePanel, getPanel(), searchLogic, recipeLogic, ingredientTags);
        renderTags = new IngredientSearchTags(renderPage, ingredientTagPanel, ingredientTags);
        createHandlers();

        getPanel().add(layout, BorderLayout.CENTER);
        SwingUtilities.invokeLater(() -> getPanel().requestFocusInWindow());
    }

    private JPanel createRecipesTitlePanel()
    {
        JPanel recipesTitle = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JLabel title = new JLabel("Recipes Found:");
        title.setFont(TITLE_FONT_STYLE);
        recipesTitle.add(title);
        Dimension preferredSize = recipesTitle.getPreferredSize();
        recipesTitle.setMaximumSize(new Dimension(Integer.MAX_VALUE, preferredSize.height));
        return recipesTitle;
    }

    private JScrollPane createRecipePanel() 
    {
        recipePanel = new JPanel();
        recipePanel.setLayout(new BoxLayout(recipePanel, BoxLayout.Y_AXIS));
        return new JScrollPane(recipePanel);
    }

    private JScrollPane createIngredientTagsPanel()
    {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int WIDTH = screen.width;           
        final int HEIGHT = (int) (screen.height * 0.1); 
        Dimension size = new Dimension(WIDTH, HEIGHT);

        ingredientTagPanel = new JPanel();
        ingredientTagPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JScrollPane ingredientTagScrollPanel = new JScrollPane(ingredientTagPanel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        ingredientTagScrollPanel.setPreferredSize(size);
        ingredientTagScrollPanel.setMaximumSize(size);
        ingredientTagScrollPanel.setMinimumSize(size);
        return ingredientTagScrollPanel;
    }

    // Creates handlers that deals with the dropdown 
    private void createHandlers()
    {
        JPopupMenu dropdown = new JPopupMenu();
        IngredientSearchClickHandler clickHandler = new IngredientSearchClickHandler(renderTags, searchField);
        IngredientSearchDropdownHandler searchHandler = new IngredientSearchDropdownHandler(searchLogic, dropdown, clickHandler);
        new DropdownTrigger(searchField, dropdown, searchHandler);
    }
}
