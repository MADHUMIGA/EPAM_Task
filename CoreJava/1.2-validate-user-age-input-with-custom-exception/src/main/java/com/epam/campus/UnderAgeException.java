package com.epam.campus;


/**
 * Custom unchecked exception thrown when the provided age
 * does not meet the minimum eligibility criteria.
 */
public class UnderAgeException extends RuntimeException{

    /**
     * Constructs a new {@code UnderAgeException} with the specified detail message.
     *
     * @param message the detail message explaining the cause of the exception
     */
    public UnderAgeException(String message) {
        super(message);
    }
}
