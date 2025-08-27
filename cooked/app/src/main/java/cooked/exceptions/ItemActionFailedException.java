package cooked.exceptions;

public class ItemActionFailedException extends IllegalArgumentException 
{
    public ItemActionFailedException(String message) 
    {
        super(message);
    }    
}
