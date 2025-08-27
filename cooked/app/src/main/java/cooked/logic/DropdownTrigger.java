package cooked.logic;

import javax.swing.JPopupMenu;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import cooked.presentation.interfaces.*;

public class DropdownTrigger 
{
    private final JTextField searchField; 
    private final JPopupMenu dropdown; 
    private final IDropdownSearchHandler searchHandler;     

    public DropdownTrigger (JTextField searcField, JPopupMenu dropdown, IDropdownSearchHandler searchHandler)
    {
        this.searchField = searcField; 
        this.searchHandler = searchHandler; 
        this.dropdown = dropdown; 

        this.searchField.getDocument().addDocumentListener(new DocumentListener() 
        {
            public void insertUpdate(DocumentEvent e) { showDropDown(); }
            public void removeUpdate(DocumentEvent e) { showDropDown(); }
            public void changedUpdate(DocumentEvent e) { showDropDown(); }
        });
    }

    private void showDropDown() 
    {
        String query = searchField.getText().trim(); 
        dropdown.removeAll();

        if(!query.isEmpty())
        {
            searchHandler.searchDisplay(query); 
        }

        // dropdown view 
        if (dropdown.getComponentCount() > 0) 
        {
            dropdown.setFocusable(false);
            dropdown.setPopupSize(searchField.getParent().getWidth(), dropdown.getPreferredSize().height);
            dropdown.show(searchField, 0, searchField.getHeight());
            dropdown.revalidate(); 
            dropdown.repaint();
        } 
        else 
        {
            dropdown.setVisible(false);
        }
    }

    public JPopupMenu getDropdown() 
    {
        return dropdown;
    }
}
