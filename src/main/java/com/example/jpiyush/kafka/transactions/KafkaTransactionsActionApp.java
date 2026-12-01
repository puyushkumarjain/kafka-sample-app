package com.example.jpiyush.kafka.transactions;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaTransactionsActionApp {

	static void main() {
		SpringApplication.run(KafkaTransactionsActionApp.class, "--section=kafkatransactions", "--config=01-processor");
	}

}
