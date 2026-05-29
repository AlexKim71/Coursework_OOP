package ua.opnu.labwork2.exception;

/**
 * BadRequestException - Exception thrown when request data is invalid
 * Виняток, викинутий коли дані запиту невалідні
 */
public class BadRequestException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}

