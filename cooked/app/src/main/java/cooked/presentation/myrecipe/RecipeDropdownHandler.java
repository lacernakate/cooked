package cooked.presentation.myrecipe;

import java.util.List;

import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTextField;

import cooked.presentation.interfaces.*;
import cooked.logic.recipe.RecipeController;
import cooked.objects.Recipe;

public class RecipeDropdownHandler implements IDropdownSearchHandler
{
    private final RecipeController recipeLogic;
    private final JPopupMenu dropdown;
    private final IDropdownClickHandler<Recipe> clickHandler;

    public RecipeDropdownHandler(RecipeController recipeLogic, JPopupMenu dropdown,
                                  IDropdownClickHandler<Recipe> clickHandler) 
    {
        this.recipeLogic = recipeLogic;
        this.dropdown = dropdown;
        this.clickHandler = clickHandler;
    }

    @Override
    public void searchDisplay(String query) 
    {
        List<Recipe> matches = recipeLogic.getUserRecipesContaining(query);

        for (Recipe recipe : matches)
        {
            JMenuItem item = new JMenuItem(recipe.getName());
            item.setFont(new JTextField().getFont());
            item.addActionListener(e -> clickHandler.onClick(recipe));
            dropdown.add(item);
        }
    }
}
