package cooked.presentation.popupmanager;

import java.awt.Component;
import java.awt.event.ActionListener;
import java.util.Arrays;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import cooked.Strings;

public class PopupsDisplay 
{
    
    /**
     * Displays a popup with the specified panel and title.
     *
     * @param parent The parent component for the dialog.
     * @param panel The panel to display.
     * @param title The dialog title.
     * @return The result of the user's input (e.g., OK or Cancel).
     */
    public static void displayInputPopup(Component parent, JPanel panel, String title, ActionListener okEvent) 
    {
        JButton okButton = new JButton(Strings.ok);
        okButton.addActionListener(okEvent);
        okButton.addActionListener(e -> SwingUtilities.getWindowAncestor(okButton).dispose());
        JButton cancelButton = new JButton(Strings.cancel);
        cancelButton.addActionListener(e -> SwingUtilities.getWindowAncestor(cancelButton).dispose());

        displayDialogPopup(Arrays.asList(okButton, cancelButton).toArray(), parent, panel, title);
    }

    /**
     * Shows an error popup.
     *
     * @param parentComponent The parent component for the dialog.
     * @param title The dialog title.
     * @param message The error message to display.
     */
    public static void displayErrorPopup(Component parentComponent, String title, String message) 
    {
        JOptionPane.showMessageDialog(
            parentComponent,
            message,
            title,
            JOptionPane.ERROR_MESSAGE
        );
    }

    /*
     * This method is used to display popups with custom buttons
     */
    public static int displayDialogPopup ( Object[] options, Component parent, JPanel panel, String title)
    {   
        return JOptionPane.showOptionDialog(
            parent,
            panel,
            title,
            JOptionPane.YES_NO_OPTION,
            JOptionPane.PLAIN_MESSAGE, 
            null,                     
            options,                   
            options[0]                 
        );
    }
}
