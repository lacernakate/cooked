package cooked.presentation.popupmanager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * A utility class for creating and displaying popups.
 */
public class PopupCreation 
{

    /**
     * Creates a JPanel with a specified GridLayout and a list of components.
     *
     * @param layout The GridLayout to use.
     * @param components The list of labels/fields/components to add.
     * @return A JPanel containing the provided components.
     */
    public static JPanel createPopupPanel(LayoutManager layout, List<JComponent> components) 
    {
        JPanel panel = new JPanel(layout);
        for (JComponent comp : components) 
        {
            panel.add(comp);
        }
        return panel;
    }
}
