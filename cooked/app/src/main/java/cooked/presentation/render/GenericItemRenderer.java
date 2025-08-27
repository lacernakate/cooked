package cooked.presentation.render;

import javax.swing.*;

import cooked.presentation.interfaces.IRenderableItem;

import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Map;

public class GenericItemRenderer 
{
    /**
     * This Generic render method will create a card for item with buttons 
     */
    public static JPanel render(IRenderableItem item, Font font) 
    {
        final int BORDER = 5;
        final int PANEL_HEIGHT = 60;

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(BORDER, BORDER, BORDER, BORDER));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, PANEL_HEIGHT));

        panel.add(buildTextPanel(item, font), BorderLayout.CENTER);

        Map<String, ActionListener> actions = item.getActions();
        panel.add(buildButtonPanel(actions), BorderLayout.EAST);

        return panel;
    }

    /**
     * Helper method to build the text panel 
     */
    private static JPanel buildTextPanel(IRenderableItem item, Font font) 
    {
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(Color.LIGHT_GRAY);

        JLabel title = new JLabel(item.getDisplayTitle());
        title.setFont(font);
        textPanel.add(title);

        for (String detail : item.getDetails()) 
        {
            JLabel detailLabel = new JLabel(detail);
            detailLabel.setFont(font);
            textPanel.add(detailLabel);
        }
        return textPanel;
    }

    /**
     * helper to build button panel 
     */
    public static JPanel buildButtonPanel(Map<String, ActionListener> actions) 
    {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.LIGHT_GRAY);

        for (Map.Entry<String, ActionListener> entry : actions.entrySet()) 
        {
            JButton button = new JButton(entry.getKey());
            button.addActionListener(entry.getValue());
            buttonPanel.add(button);
        }
        return buttonPanel;
    }
}
