package cooked.presentation.panels;

import java.awt.Component;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import cooked.presentation.popupmanager.RequestIngredientPopup;

public class RequestIngredientPanel
{
    /**
     * This method will create a Panel for Requesting an ingredient, vertically laid out
     */
    public static JPanel createRequestIngredientPanelVirtical(Component parent)
    {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        return addPanelItems(panel, parent);
    }

    /**
     * This method will create a Panel for Requesting an ingredient, horizontally laid out
     */
    public static JPanel createRequestIngredientPanelHorizontal(Component parent)
    {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        return addPanelItems(panel, parent);
    }

    /*
     * Adds the panel items for the RequestIngredient panel
     */
    private static JPanel addPanelItems(JPanel panel, Component parent)
    {
        JLabel requestText = new JLabel("Want an ingredient that you don't see here?  ");

        JButton button = new JButton("Request an ingredient.");
        button.addActionListener(e -> RequestIngredientPopup.displayRequestIngredientPopup(parent));

        panel.add(requestText);
        panel.add(button);

        return panel;
    }
}
