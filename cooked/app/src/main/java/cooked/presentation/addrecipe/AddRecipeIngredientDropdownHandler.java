package cooked.presentation.addrecipe;

import cooked.logic.pantry.PantryController;
import cooked.presentation.interfaces.*;
import cooked.objects.Ingredient;

import javax.swing.*;
import java.util.List;

/**
 * Displays dropdown results for ingredients on AddRecipe page.
 */
public class AddRecipeIngredientDropdownHandler implements IDropdownSearchHandler 
{
    private final PantryController pantryLogic;
    private final JPopupMenu dropdown;
    private final IDropdownClickHandler<Ingredient> clickHandler;

    public AddRecipeIngredientDropdownHandler(PantryController pantryLogic, JPopupMenu dropdown,
                                              IDropdownClickHandler<Ingredient> clickHandler) 
    {
        this.pantryLogic = pantryLogic;
        this.dropdown = dropdown;
        this.clickHandler = clickHandler;
    }

    @Override
    public void searchDisplay(String query) 
    {
        List<Ingredient> matches = pantryLogic.getIngredientsContaining(query);
        dropdown.removeAll();

        for (Ingredient ingredient : matches) 
        {
            JMenuItem item = new JMenuItem(ingredient.getName());
            item.setFont(new JTextField().getFont());
            item.addActionListener(e -> clickHandler.onClick(ingredient));
            dropdown.add(item);
        }
    }
}
