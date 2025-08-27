package cooked.exceptions;

public class ItemAlreadyExistsException extends ItemActionFailedException
{
    public ItemAlreadyExistsException(String message)
    {
        super(message);
    }
}
