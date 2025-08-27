package cooked.presentation;

import java.awt.Font;
import java.awt.BorderLayout;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public abstract class MenuPage
{
    private JPanel contentPanel;
    private JLabel label;

    public MenuPage()
    {
        contentPanel = new JPanel(new BorderLayout());
    }

    public void createPage(String displayText)
    {
        label = new JLabel(displayText, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 30));
        this.contentPanel.add(label, BorderLayout.CENTER);
    }

    public JPanel getPanel()
    {
        return contentPanel;
    }
}
