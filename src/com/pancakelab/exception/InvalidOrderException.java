package com.pancakelab.exception;

/**
 * This exception indicates that an operation on an order is invalid in the
 * current context, such as attempting to add pancakes after preparation has
 * started or providing invalid order inputs.
 */
public class InvalidOrderException extends PancakeException {
    /**
     * Creates a new InvalidOrderException with a descriptive message.
     */
    public InvalidOrderException(String message) {
        super(message);
    }
}