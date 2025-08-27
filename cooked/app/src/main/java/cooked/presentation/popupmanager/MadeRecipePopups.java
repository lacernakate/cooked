package cooked.presentation.popupmanager;

import java.awt.Component;
import java.util.Arrays;

import javax.swing.JButton;
import javax.swing.JOptionPane;

public class MadeRecipePopups 
{
    /**
     * Displays a confirmation popup asking the user if they want to mark a recipe as "Made".
     * This method will return a boolean if user want to mark it as Made or not. 
     */
    public static void displayMadeConfirmationPopup(Component parentComponent, JButton yesButton, JButton noButton) 
    {
        Object[] options = Arrays.asList(yesButton, noButton).toArray();

        JOptionPane.showOptionDialog(
        parentComponent,
        "Do you want to mark this recipe as 'Made'?\nThis will reduce the quantity of used ingredients from your pantry.",
        "WARNING",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE,
        null,
        options,
        options[0]
        );
    }

    /**
     * Displays a warning popup when the pantry does not have enough of an ingredient. Notifies that the item will be removed.
     */
    public static void displayInsufficientQuantityPopup(Component parentComponent, JButton yesButton, JButton noButton) 
    {
        Object[] options = Arrays.asList(yesButton, noButton).toArray();
        
        JOptionPane.showOptionDialog(
            parentComponent,
            "Your pantry does not have a high enough quantity of ingredients for this recipe.\nDo you want to remove as much as possible?",
            "Insufficient Quantity",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE,
            null,
            options,
            options[0]
        );
    }
}
