package com.example.jpiyush.kafka.processor.simpleprocessor.dto;

import java.util.UUID;

public record Payment(int orderId,
                      int amount,
                      UUID paymentId) {
}
