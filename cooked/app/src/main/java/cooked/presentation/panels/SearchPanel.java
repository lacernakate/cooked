package cooked.presentation.panels;

import javax.swing.*;

import java.awt.*;

public class SearchPanel
{

    private static final Font FONT_STYLE = new Font("SansSerif", Font.PLAIN, 16);

     /**
     * This method will create a Panel for Search
     * @return a Jpanel for Search 
     */
    public static JPanel createSearchPanel(JTextField searchField)
    {
        final int SEARCH_PANEL_HEIGHT = 45; 
        final int ICON_BORDER = 10; 
        final int BORDER_LINE_THICKNESS = 1; 
        
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, BORDER_LINE_THICKNESS, true));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setPreferredSize(new Dimension(0, SEARCH_PANEL_HEIGHT));

        JLabel iconLabel = new JLabel("Search");
        iconLabel.setFont(FONT_STYLE);
        iconLabel.setBorder(BorderFactory.createEmptyBorder(0, ICON_BORDER, 0, ICON_BORDER));

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(iconLabel, BorderLayout.EAST);

        return searchPanel;
    }
}
