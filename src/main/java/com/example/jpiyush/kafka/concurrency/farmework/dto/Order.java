package com.example.jpiyush.kafka.concurrency.farmework.dto;

public record Order(int id,
                    int customerId,
                    int amount,
                    ProductType productType) {
}