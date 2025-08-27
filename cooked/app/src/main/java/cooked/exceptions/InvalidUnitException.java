package cooked.exceptions;

public class InvalidUnitException extends ItemActionFailedException
{
    public InvalidUnitException(String message)
    {
        super(message);
    }
}
