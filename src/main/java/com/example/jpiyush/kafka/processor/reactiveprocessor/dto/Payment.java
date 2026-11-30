package com.example.jpiyush.kafka.processor.reactiveprocessor.dto;

import java.util.UUID;

public record Payment(int orderId,
                      int amount,
                      UUID paymentId) {
}
