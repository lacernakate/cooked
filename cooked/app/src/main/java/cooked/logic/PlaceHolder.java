package cooked.logic;

import javax.swing.text.JTextComponent;

import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class PlaceHolder 
{

    private static final Font FONT_STYLE = new Font("SansSerif", Font.PLAIN, 16);

    /**
     * This method will initialize the text in the searchpanel 
     */
    public static void initializeText(JTextComponent searchField, String placeHolder) 
    {
        searchField.setFont(FONT_STYLE);
        searchField.setForeground(Color.GRAY);
        searchField.setText(placeHolder);
        searchField.setEditable(true);
        searchField.setBorder(null);
    }

    public static void addBehaviour(JTextComponent searchField, String placeHolder)
    {
        searchField.addFocusListener(new FocusAdapter()
        {
            public void focusGained(FocusEvent e)
            {
                clearText(searchField, placeHolder);
            }

            public void focusLost(FocusEvent e)
            {
                restoreText(searchField, placeHolder);
            }
        });
    }

    /**
     * helper method for PlaceHolderBehavior()
     */
    private static void clearText(JTextComponent searchField, String placeHolder)
    {
        if (searchField.getText().equals(placeHolder))
        {
            searchField.setText("");
            searchField.setForeground(Color.BLACK);
        }
    }

    /**
     * helper method for PlaceHolderBehavior()
     */
    private static void restoreText(JTextComponent searchField, String placeHolder)
    {
        if (searchField.getText().isEmpty())
        {
            searchField.setForeground(Color.GRAY);
            searchField.setText(placeHolder);
        }
    }
}
