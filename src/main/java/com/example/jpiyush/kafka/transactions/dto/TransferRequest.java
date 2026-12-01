package com.example.jpiyush.kafka.transactions.dto;

public record TransferRequest(String fromAccount,
                              String toAccount,
                              Integer amount) {
}
