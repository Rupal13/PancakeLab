package com.pancakelab.exception;

/**
 * This exception represents the root type for all Pancake Lab domain errors.
 * It is used to unify error handling and to keep business semantics distinct
 * from generic runtime exceptions while preserving unchecked behavior.
 */
public class PancakeException extends RuntimeException {
    /**
     * Creates a new PancakeException with a descriptive message.
     */
    public PancakeException(String message) {
        super(message);
    }

}