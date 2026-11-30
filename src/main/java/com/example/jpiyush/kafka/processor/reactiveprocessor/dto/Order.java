package com.example.jpiyush.kafka.processor.reactiveprocessor.dto;

public record Order(int id,
                    int customerId,
                    int amount,
                    ProductType productType) {
}