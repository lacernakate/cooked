package cooked.presentation.myrecipe;

import cooked.Strings;
import cooked.logic.Mapper;
import cooked.objects.Recipe;
import cooked.presentation.interfaces.IRenderableItem;

import java.awt.event.ActionListener;
import java.util.*;

public class RecipeItemDisplay implements IRenderableItem 
{
    private final Recipe recipe;
    private final ActionListener viewListener;
    private final ActionListener deleteListener;

    public RecipeItemDisplay(Recipe recipe, ActionListener viewListener, ActionListener deleteListener) 
    {
        this.recipe = recipe;
        this.viewListener = viewListener;
        this.deleteListener = deleteListener;
    }

    public String getDisplayTitle() 
    {
        return recipe.getName();
    }

    public List<String> getDetails() 
    {
        return Collections.emptyList();
    }

    public Map<String, ActionListener> getActions() 
    {
        Map<String, ActionListener> map = new LinkedHashMap<>();
        Mapper.tryPut(map, Strings.view, viewListener);
        Mapper.tryPut(map, Strings.delete, deleteListener);
        return map;
    }
}
