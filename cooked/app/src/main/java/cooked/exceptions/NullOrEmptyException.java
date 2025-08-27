package cooked.exceptions;

public class NullOrEmptyException extends ItemActionFailedException
{
    public NullOrEmptyException(String message)
    {
        super(message);
    }
}
