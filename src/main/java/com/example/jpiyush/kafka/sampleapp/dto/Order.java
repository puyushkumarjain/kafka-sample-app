package com.example.jpiyush.kafka.sampleapp.dto;

public record Order(int id,
                    int customerId,
                    int amount,
                    ProductType productType) {
}