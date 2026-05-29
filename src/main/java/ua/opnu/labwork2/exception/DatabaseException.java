package ua.opnu.labwork2.exception;

/**
 * DatabaseException - Exception thrown when database operation fails
 * Виняток, викинутий коли операція з базою даних не вдалася
 */
public class DatabaseException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DatabaseException(String message) {
        super(message);
    }

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }
}

