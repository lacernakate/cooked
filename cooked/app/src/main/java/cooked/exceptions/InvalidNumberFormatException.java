package cooked.exceptions;

public class InvalidNumberFormatException extends ItemActionFailedException
{
    public InvalidNumberFormatException(String message)
    {
        super(message);
    }
}
