package ua.opnu.labwork2.exception;

/**
 * ConflictException - Exception thrown when a conflict occurs (e.g., duplicate resource)
 * Виняток, викинутий коли виникає конфлікт (наприклад, дублювання ресурсу)
 */
public class ConflictException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ConflictException(String message) {
        super(message);
    }

    public ConflictException(String message, Throwable cause) {
        super(message, cause);
    }
}

