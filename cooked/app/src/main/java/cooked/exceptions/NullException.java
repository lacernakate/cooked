package cooked.exceptions;

public class NullException extends ItemActionFailedException
{
    public NullException(String message)
    {
        super(message);
    }
}
