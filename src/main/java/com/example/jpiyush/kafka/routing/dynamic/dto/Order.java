package com.example.jpiyush.kafka.routing.dynamic.dto;

public record Order(int id,
                    int customerId,
                    int amount,
                    ProductType productType) {
}