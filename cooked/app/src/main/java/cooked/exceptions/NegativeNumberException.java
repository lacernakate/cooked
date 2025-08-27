package cooked.exceptions;

public class NegativeNumberException extends ItemActionFailedException
{
    public NegativeNumberException(String message)
    {
        super(message);
    }
}
