package com.example.jpiyush.kafka.processor.reactiveprocessor.dto;

public record Shipment(int orderId,
                       String trackingId) {
}
