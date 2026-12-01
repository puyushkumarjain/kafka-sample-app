package com.example.jpiyush.kafka.errorhandling.exceptions;

public class ServiceUnavailableException extends RuntimeException {

    private static final String MESSAGE = "Service unavailable";

    public ServiceUnavailableException() {
        super(MESSAGE);
    }

}
