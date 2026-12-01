package com.example.jpiyush.kafka.errorhandling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ErrorHandlingActionApp {

    static void main() {
        // Demo 1: Retry with Fixed Delay
//		SpringApplication.run(ErrorHandlingActionApp.class, "--section=errorhandling", "--config=01-retry-fixed-delay");

        // Demo 2: Retry with Exponential Delay
//        SpringApplication.run(ErrorHandlingActionApp.class, "--section=errorhandling", "--config=02-retry-exponential-delay");

        // Demo 3: Retryable vs Non-Retryable Exceptions
//        SpringApplication.run(ErrorHandlingActionApp.class, "--section=errorhandling", "--config=03-retryable-exceptions");

        // Demo 4: Dead Letter Queue (DLQ)
        SpringApplication.run(ErrorHandlingActionApp.class, "--section=errorhandling", "--config=04-dlq");
    }

}
