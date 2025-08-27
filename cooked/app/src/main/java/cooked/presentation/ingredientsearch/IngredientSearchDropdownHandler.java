package cooked.presentation.ingredientsearch;

import cooked.logic.ingredientsearch.IngredientSearchController;
import cooked.presentation.interfaces.*;
import cooked.objects.Ingredient;

import javax.swing.*;
import java.util.List;

/**
 * Shows dropdown with matching ingredient names.
 */
public class IngredientSearchDropdownHandler implements IDropdownSearchHandler 
{
    private final IngredientSearchController ingredientLogic;
    private final JPopupMenu dropdown;
    private final IDropdownClickHandler<Ingredient> clickHandler;

    public IngredientSearchDropdownHandler(IngredientSearchController ingredientLogic, JPopupMenu dropdown,
                                     IDropdownClickHandler<Ingredient> clickHandler) 
    {
        this.ingredientLogic = ingredientLogic;
        this.dropdown = dropdown;
        this.clickHandler = clickHandler;
    }

    @Override
    public void searchDisplay(String query) 
    {
        List<Ingredient> matches = ingredientLogic.getIngredientsContaining(query);

        for (Ingredient ingredient : matches) 
        {
            JMenuItem item = new JMenuItem(ingredient.getName());
            item.setFont(new JTextField().getFont());
            item.addActionListener(e -> clickHandler.onClick(ingredient));
            dropdown.add(item);
        }
    }
}
