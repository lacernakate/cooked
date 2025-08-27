package cooked.exceptions;

public class DatabaseSchemaErrorException extends RuntimeException 
{
    public DatabaseSchemaErrorException(String message) 
    {
        super(message);
    }
}

