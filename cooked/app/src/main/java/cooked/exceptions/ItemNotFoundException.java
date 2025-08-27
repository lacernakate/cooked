package cooked.exceptions;

/**
 * This exception gets thrown when operation try to use Item which doesn't exist. 
 */
public class ItemNotFoundException extends ItemActionFailedException 
{
    public ItemNotFoundException(String message) 
    {
        super(message);
    }    
}
