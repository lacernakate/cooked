package cooked.presentation.ingredientsearch;

import java.awt.event.ActionListener;
import java.util.*;

import cooked.logic.Mapper;
import cooked.presentation.interfaces.IRenderableItem;

public class IngredientTagDisplay implements IRenderableItem 
{
    private final String ingredientName;
    private final ActionListener deleteListener;

    public IngredientTagDisplay(String ingredientName, ActionListener deleteListener) 
    {
        this.ingredientName = ingredientName;
        this.deleteListener = deleteListener;
    }

    public String getDisplayTitle() 
    {
        return " " + ingredientName;
    }

    public List<String> getDetails() 
    {
        return Collections.emptyList();
    }

    public Map<String, ActionListener> getActions() 
    {
        Map<String, ActionListener> map = new LinkedHashMap<>();
        Mapper.tryPut(map, "X", deleteListener);
        return map;
    }
}