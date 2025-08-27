package cooked.presentation.pantry;

import java.util.List;

import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTextField;

import cooked.logic.pantry.PantryController;
import cooked.objects.Ingredient;
import cooked.presentation.interfaces.*;

/**
 * This class handles the search results appear in drop down for PantryItems
 */
public class PantryDropdownHandler implements IDropdownSearchHandler 
{
     private final PantryController pantryLogic;
    private final JPopupMenu dropdown;
    private final IDropdownClickHandler<Ingredient> clickHandler;

    public PantryDropdownHandler(PantryController pantryLogic, JPopupMenu dropdown,
                                  IDropdownClickHandler<Ingredient> clickHandler) 
    {
        this.pantryLogic = pantryLogic;
        this.dropdown = dropdown;
        this.clickHandler = clickHandler;
    }

    public void searchDisplay(String query) 
    {
        List<Ingredient> matches = pantryLogic.getIngredientsContaining(query);

        for (Ingredient ingredient : matches) 
        {   
            JMenuItem item = new JMenuItem(ingredient.getName());
            item.setFont(new JTextField().getFont());
            item.addActionListener(e -> clickHandler.onClick(ingredient));
            
            dropdown.add(item);
        }
    }
}
