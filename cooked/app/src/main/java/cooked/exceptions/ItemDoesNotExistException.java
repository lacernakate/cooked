package cooked.exceptions;

public class ItemDoesNotExistException extends ItemActionFailedException
{
    public ItemDoesNotExistException(String message)
    {
        super(message);
    }
}
