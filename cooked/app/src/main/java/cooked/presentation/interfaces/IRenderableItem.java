package cooked.presentation.interfaces;

import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;

/**
 * Interface for renderable items, in our case it will be Recipes and Pantryitems 
 */
public interface IRenderableItem 
{
    String getDisplayTitle();
    List<String> getDetails();
    Map<String, ActionListener> getActions();
}
