package com.example.jpiyush.kafka.errorhandling.exceptions;

public class InputValidationException extends RuntimeException {

    private static final String MESSAGE = "Invalid orderId: %d";

    public InputValidationException(Integer orderId) {
        super(MESSAGE.formatted(orderId));
    }

}
