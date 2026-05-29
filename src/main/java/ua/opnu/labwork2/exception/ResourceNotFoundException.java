package ua.opnu.labwork2.exception;

/**
 * ResourceNotFoundException - Exception thrown when a requested resource is not found
 * Виняток, викинутий коли запитаний ресурс не знайдено
 */
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public static ResourceNotFoundException of(String resourceName, Long id) {
        return new ResourceNotFoundException(
            String.format("%s with ID %d not found", resourceName, id)
        );
    }

    public static ResourceNotFoundException of(String resourceName, String value) {
        return new ResourceNotFoundException(
            String.format("%s '%s' not found", resourceName, value)
        );
    }
}

