package cooked.presentation.pantry;

import cooked.Strings;
import cooked.logic.Mapper;
import cooked.objects.PantryItem;
import cooked.presentation.interfaces.IRenderableItem;

import java.awt.event.ActionListener;
import java.util.*;

public class PantryItemDisplay implements IRenderableItem 
{
    private final PantryItem item;
    private final ActionListener editListener;
    private final ActionListener deleteListener;

    public PantryItemDisplay(PantryItem item, ActionListener editListener, ActionListener deleteListener) 
    {
        this.item = item;
        this.editListener = editListener;
        this.deleteListener = deleteListener;
    }

    public String getDisplayTitle() 
    {
        return item.getIngredient().getName();
    }

    public List<String> getDetails() 
    {
        return List.of("Amount: " + item.getAmountOfUnits() + " " + item.getIngredient().getUnifOfMeasurement() + "(s)");
    }

    public Map<String, ActionListener> getActions() 
    {
        Map<String, ActionListener> map = new LinkedHashMap<>();
        Mapper.tryPut(map, Strings.edit, editListener);
        Mapper.tryPut(map, Strings.delete, deleteListener);
        return map;
    }
}