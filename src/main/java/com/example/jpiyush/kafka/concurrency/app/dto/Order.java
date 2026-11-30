package com.example.jpiyush.kafka.concurrency.app.dto;

public record Order(int id,
                    int customerId,
                    int amount,
                    ProductType productType) {
}