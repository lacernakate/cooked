package cooked.presentation.addrecipe;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import cooked.Strings;
import cooked.exceptions.EmptyListException;
import cooked.objects.PantryItem;
import cooked.persistence.Validate;
import cooked.presentation.panels.RequestIngredientPanel;
import cooked.presentation.panels.SearchPanel;
import cooked.presentation.pantry.PantryItemDisplay;
import cooked.presentation.render.*;

/**
 * This class will setup the whole Add Recipe Page 
 */
public class AddRecipePageSetup 
{
    private static final Font FONT_STYLE = new Font("SansSerif", Font.PLAIN, 16);
    private static final int PANEL_BORDER = 30;

    private final AddRecipe addRecipe;
    private JPanel pantryListPanel;

    public AddRecipePageSetup(AddRecipe addRecipe) 
    {
        this.addRecipe = addRecipe;
    }

    /**
     * This will layout all the components on page
     */
    public void layoutComponents(JTextField searchField) 
    {
        JPanel layout = new JPanel(new BorderLayout(PANEL_BORDER, PANEL_BORDER));
        layout.setBorder(BorderFactory.createEmptyBorder(PANEL_BORDER, PANEL_BORDER, PANEL_BORDER, PANEL_BORDER));

        JPanel centerPanel = buildCenterPanel(searchField); 
        JButton addRecipeButton = createAddRecipeButton(); 

        layout.add(centerPanel, BorderLayout.CENTER);
        layout.add(addRecipeButton, BorderLayout.SOUTH);
        addRecipe.getPanel().add(layout, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> addRecipe.getPanel().requestFocusInWindow());
    }

    /**
     * Helper method buil panel
     * @param searchField
     * @return
     */
    private JPanel buildCenterPanel(JTextField searchField)
    {
        JPanel leftPanel = buildLeftFormPanel();
        JPanel rightPanel = buildRightIngredientPanel(searchField);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);

        return centerPanel; 
    }

    /*
     *  Left side is the name, description and instruction area 
     */
    private JPanel buildLeftFormPanel()
    {
        addRecipe.setNameArea(new JTextArea());
        addRecipe.setDescArea(new JTextArea());
        addRecipe.setInstructionsArea(new JTextArea());

        JPanel nameTextBox = createTextBox(addRecipe.getNameArea(), "Name:", true);
        JPanel descTextBox = createTextBox(addRecipe.getDescArea(), "Description:", true);
        JPanel instructionsTextBox = createTextBox(addRecipe.getInstructionsArea(), "Instructions:", true);

        JPanel descAndInstructionsPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        descAndInstructionsPanel.add(descTextBox);
        descAndInstructionsPanel.add(instructionsTextBox);

        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.add(nameTextBox, BorderLayout.NORTH);
        leftPanel.add(descAndInstructionsPanel, BorderLayout.CENTER);
        
        return leftPanel; 
    }

    /**
     * Right side the ingredient search 
     * @param searchField
     * @return
     */
    private JPanel buildRightIngredientPanel(JTextField searchField)
    {
        pantryListPanel = new JPanel();
        pantryListPanel.setLayout(new BoxLayout(pantryListPanel, BoxLayout.Y_AXIS));

        JPanel rightPanel = new JPanel(new BorderLayout(PANEL_BORDER, PANEL_BORDER));
        rightPanel.add(SearchPanel.createSearchPanel(searchField), BorderLayout.NORTH);
        rightPanel.add(new JScrollPane(pantryListPanel), BorderLayout.CENTER);
        rightPanel.add(RequestIngredientPanel.createRequestIngredientPanelVirtical(addRecipe.getPanel()), BorderLayout.SOUTH);
        
        return rightPanel; 
    }

    
    private JButton createAddRecipeButton()
    {
        JButton addRecipeButton = new JButton("Add recipe");
        addRecipeButton.setBackground(new Color(240, 153, 255));
        addRecipeButton.addActionListener(e -> addRecipe.handleAddPopup());

        return addRecipeButton; 
    }

    // This will show ingredient list for a recipe 
    public void renderPantryItems(ArrayList<PantryItem> pantryItemList) 
    {
        pantryListPanel.removeAll();
        try 
        {
            Validate.isEmptyList(pantryItemList, Strings.listNotEmpty);
            // Use hex to get a multi-color string
            final String DARK_GRAY = "#404040";
            String labelString = "<html><span style='color:" + DARK_GRAY + ";'>" + "No ingredients in your recipe to display!" + 
                                "</span><span style='color:red;'>*</span></html>";
            JLabel emptyLabel = new JLabel(labelString);            
            emptyLabel.setFont(FONT_STYLE);
            pantryListPanel.add(emptyLabel);
        } 
        catch (EmptyListException e) 
        {
            for (PantryItem item : pantryItemList) 
            {
                PantryItemDisplay display = new PantryItemDisplay(item, null, ev -> {
                    pantryItemList.remove(item);
                    renderPantryItems(pantryItemList);
                });
                pantryListPanel.add(GenericItemRenderer.render(display, new Font("SansSerif", Font.PLAIN, 16)));
            }
        }
        pantryListPanel.revalidate();
        pantryListPanel.repaint();
    }

    /**
     * Helper to create text area
     */
    private JPanel createTextBox(JTextArea textArea, String label, boolean mandatory) 
    {
        JPanel textBox = new JPanel(new BorderLayout(5, 5));
        JLabel textLabel = mandatory ? 
        makeMandatoryLabel(label) : new JLabel(label);

        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        textBox.add(textLabel, BorderLayout.NORTH);
        textBox.add(scrollPane, BorderLayout.CENTER);
        return textBox;
    }

    private JLabel makeMandatoryLabel(String label)
    {
        String formattedLabel = "<html>" + label + " <span style='color:red;'>*</span></html>";
        return new JLabel(formattedLabel);
    }
}
