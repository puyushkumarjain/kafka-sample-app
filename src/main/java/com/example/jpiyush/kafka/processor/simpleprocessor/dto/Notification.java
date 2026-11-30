package com.example.jpiyush.kafka.processor.simpleprocessor.dto;

public record Notification(int orderId,
                           NotificationChannel channel,
                           String recipient) {
}
