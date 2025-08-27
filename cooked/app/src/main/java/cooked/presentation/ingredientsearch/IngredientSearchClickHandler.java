package cooked.presentation.ingredientsearch;

import javax.swing.JTextField;

import cooked.objects.Ingredient;
import cooked.presentation.interfaces.*;;

/**
 * Handles click actions on ingredient dropdown items.
 */
public class IngredientSearchClickHandler implements IDropdownClickHandler<Ingredient> 
{
    private final IngredientSearchTags ingredientSearchTags;
    private final JTextField searchField; 

    public IngredientSearchClickHandler(IngredientSearchTags ingredientSearchTags, JTextField searchField) 
    {
        this.ingredientSearchTags = ingredientSearchTags;
        this.searchField = searchField; 
    }

    @Override
    public void onClick(Ingredient ingredient) 
    {
        searchField.setText("");        
        searchField.transferFocus();
        ingredientSearchTags.addIngredientTag(ingredient.getName());
    }
}
