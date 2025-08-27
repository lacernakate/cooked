package cooked.logic;

import java.awt.event.ActionListener;
import java.util.Map;

/*
 * This class deals for the logic of adding actions to maps without callers having to check for if their parameters are null
 */
public class Mapper
{
    /*
     * Puts the key/listener into map if they are not null
     */
    public static void tryPut(Map<String, ActionListener> map, String key, ActionListener listener)
    {
        if (key != null && listener != null)
        {
            map.put(key, listener);
        }
    }
}
