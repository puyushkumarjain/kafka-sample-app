package com.example.jpiyush.kafka.consumer.simpleconsumeraction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SimpleConsumerActionApp {

	public static void main(String[] args) {
		SpringApplication.run(
				SimpleConsumerActionApp.class,
				"--section=simpleconsumeraction",
				"--config=simple-consumer-multiple-topics"
		);
	}

}
