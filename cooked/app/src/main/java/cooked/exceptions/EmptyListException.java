package cooked.exceptions;

public class EmptyListException extends ItemActionFailedException
{
    public EmptyListException(String message)
    {
        super(message);
    }
}
