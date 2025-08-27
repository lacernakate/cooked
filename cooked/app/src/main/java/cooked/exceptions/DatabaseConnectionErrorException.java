package cooked.exceptions;

public class DatabaseConnectionErrorException extends RuntimeException 
{
    public DatabaseConnectionErrorException(String message) 
    {
        super(message);
    }
}

