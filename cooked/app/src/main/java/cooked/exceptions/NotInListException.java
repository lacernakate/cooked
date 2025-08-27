package cooked.exceptions;

public class NotInListException extends ItemActionFailedException
{
    public NotInListException(String message)
    {
        super(message);
    }
}
