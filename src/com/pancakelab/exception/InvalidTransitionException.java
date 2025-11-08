package com.pancakelab.exception;

/**
 * This exception signals that a requested order state transition is not
 * permitted by the lifecycle rules enforced by the domain model.
 */
public class InvalidTransitionException extends PancakeException {
    /**
     * Creates a new InvalidTransitionException with a descriptive message.
     */
    public InvalidTransitionException(String message) {
        super(message);
    }
}