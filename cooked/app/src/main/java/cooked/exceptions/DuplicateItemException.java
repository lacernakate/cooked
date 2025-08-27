package cooked.exceptions;

public class DuplicateItemException extends ItemActionFailedException
{
    public DuplicateItemException(String message)
    {
        super(message);
    }
}
