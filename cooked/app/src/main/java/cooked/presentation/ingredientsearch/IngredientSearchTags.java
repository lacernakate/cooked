package cooked.presentation.ingredientsearch;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import cooked.Strings;
import cooked.exceptions.EmptyListException;
import cooked.persistence.Validate;
import cooked.presentation.render.*;

public class IngredientSearchTags 
{
    public static final String PAGE_NAME = "Search by Ingredient"; 

    private static final Font FONT_STYLE = new Font("SansSerif", Font.PLAIN, 16);

    private JPanel ingredientTagPanel;
    private List<String> tags;

    private RenderIngredientSearch render;

    /**
     * This method will initialize the components.
     */
    public IngredientSearchTags(RenderIngredientSearch render, JPanel ingredientTagPanel, List<String> tags) 
    {
        this.render = render;
        this.ingredientTagPanel = ingredientTagPanel; 
        this.tags = tags;
    }

    /*
     * Adds an ingredient to the list of tags being searched
     */
    public void addIngredientTag(String tag)
    {
        tags.remove(tag); // If tag is already on this search, remove then add again to ensure no duplicates
        tags.add(tag);
        renderIngredientTags();
        render.renderRecipes();
    }

    /*
     * This method will display all of the current ingredient tags in the search
     */
    public void renderIngredientTags()
    {
        ingredientTagPanel.removeAll();

        try
        {
            Validate.isEmptyList(tags, Strings.listNotEmpty);
            JLabel emptyLabel = new JLabel("Ingredients in your search will appear here...");
            emptyLabel.setFont(FONT_STYLE);
            emptyLabel.setForeground(Color.GRAY);
            ingredientTagPanel.add(emptyLabel);
        }
        catch (EmptyListException exception)
        {
            for (String ingredientTag : tags)
            {
                IngredientTagDisplay displayItem = new IngredientTagDisplay(ingredientTag, 
                e -> removeIngredientTag(ingredientTag));
                ingredientTagPanel.add(GenericItemRenderer.render(displayItem, FONT_STYLE));
            }
        }
        ingredientTagPanel.revalidate();
        ingredientTagPanel.repaint();
    }

    /*
     * This method removes an ingredient tag from the search
     */
    private void removeIngredientTag(String ingredientTag)
    {
        tags.remove(ingredientTag);
        renderIngredientTags();
        render.renderRecipes();
    }
}
