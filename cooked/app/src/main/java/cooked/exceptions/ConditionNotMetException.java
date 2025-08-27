package cooked.exceptions;

public class ConditionNotMetException extends ItemActionFailedException
{
    public ConditionNotMetException(String message)
    {
        super(message);
    }
}
