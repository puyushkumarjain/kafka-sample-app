package com.example.jpiyush.kafka.transactions.dto;

public record TransactionRequest(String account,
                                 Integer amount,
                                 TransactionType type) {
}
