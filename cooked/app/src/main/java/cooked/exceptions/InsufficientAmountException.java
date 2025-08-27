package cooked.exceptions;

public class InsufficientAmountException extends ItemActionFailedException
{
    public InsufficientAmountException(String message)
    {
        super(message);
    }
}
