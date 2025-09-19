package com.user.service.Exception;

public class ResourceNotFoundException extends RuntimeException {

    // Constructor with a custom message
    public ResourceNotFoundException(String message) {
        super(message);
    }

    // Constructor to provide detailed error (useful for debugging)
    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s not found with %s : '%s'", resourceName, fieldName, fieldValue));
    }

    // Default constructor with a generic message
    public ResourceNotFoundException() {
        super("Resource not found");
    }
}
