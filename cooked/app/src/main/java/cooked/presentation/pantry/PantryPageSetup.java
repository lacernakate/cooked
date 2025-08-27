package cooked.presentation.pantry;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import cooked.logic.pantry.PantryController;
import cooked.objects.PantryItem;
import cooked.presentation.panels.RequestIngredientPanel;
import cooked.presentation.panels.SearchPanel;
import cooked.presentation.render.GenericItemRenderer;
import cooked.Strings;
import cooked.exceptions.EmptyListException;
import cooked.persistence.Validate;

public class PantryPageSetup 
{
    private static final Font FONT_STYLE = new Font("SansSerif", Font.PLAIN, 16);
    private static final int PANEL_BORDER = 30;

    /**
     * This method will layout both panels on the screen
     */
    public static void setupLayout(Pantry pantryPage, JTextField searchField, JPanel pantryListPanel) 
    {
        JPanel layout = new JPanel(new BorderLayout(PANEL_BORDER, PANEL_BORDER));
        layout.setBorder(BorderFactory.createEmptyBorder(PANEL_BORDER, PANEL_BORDER, PANEL_BORDER, PANEL_BORDER));

        layout.add(SearchPanel.createSearchPanel(searchField), BorderLayout.NORTH);
        layout.add(createPantryListScrollPanel(pantryListPanel), BorderLayout.CENTER);
        layout.add(RequestIngredientPanel.createRequestIngredientPanelHorizontal(pantryPage.getPanel()), BorderLayout.SOUTH);

        pantryPage.getPanel().add(layout, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> pantryPage.getPanel().requestFocusInWindow());
    }

    /**
     * This method will be creating a panel to show the pantry Item List
     */
    public static JScrollPane createPantryListScrollPanel(JPanel pantryListPanel) 
    {
        pantryListPanel.setLayout(new BoxLayout(pantryListPanel, BoxLayout.Y_AXIS));
        return new JScrollPane(pantryListPanel);
    }

    /**
     * this is a helper method to createPantryPanel and render it. 
     * It also shows the message when someone click the buttons to edit or delete. 
     */
    public static void renderPantryItems(JPanel pantryListPanel, PantryController pantryLogic, Pantry pantryPage) 
    {
        pantryListPanel.removeAll();
        List<PantryItem> pantryItems = pantryLogic.getAllPantryItems();

        try 
        {
            Validate.isEmptyList(pantryItems, Strings.listNotEmpty);
            JLabel emptyLabel = new JLabel("No item in your pantry to display!");
            emptyLabel.setFont(FONT_STYLE);
            emptyLabel.setForeground(Color.DARK_GRAY);
            pantryListPanel.add(emptyLabel);
        } 
        catch (EmptyListException exception) 
        {
            for (PantryItem item : pantryItems) 
            {
                PantryItemDisplay displayItem = new PantryItemDisplay(
                    item,
                    ev -> pantryPage.handleEditPopup(item.getIngredient().getName()),
                    ev -> pantryPage.handleDelete(item.getIngredient().getName())
                );
                pantryListPanel.add(GenericItemRenderer.render(displayItem, FONT_STYLE));
            }
        }
        pantryListPanel.revalidate();
        pantryListPanel.repaint();
    }
}
