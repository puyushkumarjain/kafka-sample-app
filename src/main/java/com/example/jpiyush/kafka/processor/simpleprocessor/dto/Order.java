package com.example.jpiyush.kafka.processor.simpleprocessor.dto;

public record Order(int id,
                    int customerId,
                    int amount,
                    ProductType productType) {
}