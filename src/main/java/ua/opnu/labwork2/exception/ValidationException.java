package ua.opnu.labwork2.exception;

/**
 * ValidationException - Exception thrown when validation fails
 * Виняток, викинутий коли валідація не вдалася
 */
public class ValidationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}

