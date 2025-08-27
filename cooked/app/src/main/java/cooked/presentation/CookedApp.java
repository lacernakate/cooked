package cooked.presentation;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import cooked.presentation.addrecipe.AddRecipe;
import cooked.presentation.ingredientsearch.IngredientSearch;
import cooked.presentation.myrecipe.MyRecipes;
import cooked.presentation.pantry.Pantry;

public class CookedApp
{
    private JFrame frame;
    private JPanel contentPanel;
    private JButton pantryButton, ingredientSearchButton, myRecipesButton, addRecipeButton;
    private MenuPageFactory pageFactory;

    public CookedApp(MenuPageFactory pageFactory)
    {
        this.pageFactory = pageFactory; 
        initializeUi();
    }

    public void initializeUi()
    {
        final int NAV_WIDTH = 20;
        final int NAV_HEIGHT = 10;
        
        // creates the main app layout
        frame = new JFrame("Cooked App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLayout(new BorderLayout());
        frame.setResizable(true);

        // Central panel that changes content based on selected page
        contentPanel = new JPanel(new BorderLayout());
        frame.add(contentPanel, BorderLayout.CENTER);

        // Bottom navigation
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, NAV_WIDTH, NAV_HEIGHT));
        navPanel.setBackground(Color.LIGHT_GRAY);

        pantryButton = createNavButton(Pantry.PAGE_NAME);
        ingredientSearchButton = createNavButton(IngredientSearch.PAGE_NAME);
        myRecipesButton = createNavButton(MyRecipes.PAGE_NAME);
        addRecipeButton = createNavButton(AddRecipe.PAGE_NAME);

        navPanel.add(pantryButton);
        navPanel.add(ingredientSearchButton);
        navPanel.add(myRecipesButton);
        navPanel.add(addRecipeButton);

        frame.add(navPanel, BorderLayout.SOUTH);

        // Default page
        switchPage(Pantry.PAGE_NAME);

        frame.setVisible(true);
    }

    private JButton createNavButton(String name)
    {
        
        JButton button = new JButton(name);

        button.addActionListener(e -> switchPage(name));
        return button;
    }

    /*
     * Switches pages depending on what button was clicked
     */
    private void switchPage(String name)
    {
        MenuPage page = pageFactory.createMenuPage(name);
        contentPanel.removeAll();
        contentPanel.add(page.getPanel());
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    public JFrame getFrame()
    {
        return frame;
    }
}
