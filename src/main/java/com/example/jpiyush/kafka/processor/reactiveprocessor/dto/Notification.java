package com.example.jpiyush.kafka.processor.reactiveprocessor.dto;

public record Notification(int orderId,
                           NotificationChannel channel,
                           String recipient) {
}
