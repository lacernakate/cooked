package cooked.presentation.popupmanager;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.util.Arrays;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

import cooked.exceptions.NullOrEmptyException;
import cooked.persistence.Validate;

public class RequestIngredientPopup
{
    private static final String SUCCESS = "Requested Submitted!";

    /*
     * Displays a request ingredient popup that allows a user to input a message and fakes sending it to the server (lol)
     */
    public static void displayRequestIngredientPopup(Component parent)
    {
        displayRequestIngredientPopupWithError(parent, null);
    }

    private static void displayRequestIngredientPopupWithError(Component parent, String errorMessage)
    {
        final int TEXTBOX_WIDTH = 100;
        final int TEXTBOX_HEIGHT = 100;
        JLabel message = new JLabel("What ingredient would you like added?");

        JTextArea inputField = new JTextArea();
        inputField.setLineWrap(true);
        inputField.setWrapStyleWord(true);
        JScrollPane inputScrollField = new JScrollPane(inputField);
        inputScrollField.setPreferredSize(new Dimension(TEXTBOX_WIDTH, TEXTBOX_HEIGHT));

        JButton button = new JButton("Submit request.");
        button.addActionListener(e -> RequestIngredientPopup.handleSubmitRequest(parent, button, inputField.getText()));

        // Try to use the error message (if there is none, catch the error and display the error)
        JPanel popup;
        try
        {
            Validate.notNullOrEmpty(errorMessage, "No error message");
            JLabel errorLabel = new JLabel(errorMessage);
            errorLabel.setForeground(Color.RED);
            popup = PopupCreation.createPopupPanel(null, Arrays.asList(message, errorLabel, button, inputScrollField));
        }
        catch (NullOrEmptyException ex)
        {
            popup = PopupCreation.createPopupPanel(null, Arrays.asList(message, button, inputScrollField));
        }
        popup.setLayout(new BoxLayout(popup, BoxLayout.Y_AXIS));

        PopupsDisplay.displayDialogPopup(Arrays.asList(button).toArray(), parent, popup, "Request Ingredients");
    }

    private static void handleSubmitRequest(Component baseParent, Component parent, String message)
    {
        SwingUtilities.getWindowAncestor(parent).dispose();
        try
        {
            Validate.notNullOrEmpty(message, "Message cannot be empty.");
            displayRequestConfirmation(baseParent);
        }
        catch (NullOrEmptyException ex)
        {
            displayRequestIngredientPopupWithError(baseParent, ex.getMessage());
        }
    }

    private static void displayRequestConfirmation(Component parent)
    {
        JLabel message = new JLabel("Your message has been sent for review!");

        JButton button = new JButton("Okay");
        button.addActionListener(e -> SwingUtilities.getWindowAncestor(button).dispose());

        JPanel panel = new JPanel();
        panel.add(message);

        PopupsDisplay.displayDialogPopup(Arrays.asList(button).toArray(), parent, panel, SUCCESS);
    }
}
