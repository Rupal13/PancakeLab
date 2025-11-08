package com.pancakelab.exception;

/**
 * This exception conveys that supplied input or the current model state failed
 * explicit validation rules and the operation cannot proceed safely.
 */
public class ValidationException extends PancakeException {
    /**
     * Creates a new ValidationException with a descriptive message.
     */
    public ValidationException(String message) {
        super(message);
    }
}