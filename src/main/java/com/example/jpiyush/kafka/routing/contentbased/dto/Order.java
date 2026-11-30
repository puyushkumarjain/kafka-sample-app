package com.example.jpiyush.kafka.routing.contentbased.dto;

public record Order(int id,
                    int customerId,
                    int amount,
                    ProductType productType) {
}