package com.example.jpiyush.kafka.consumer.reactiveconsumeraction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ReactiveConsumerActionApp {

	public static void main(String[] args) {
		SpringApplication.run(
				ReactiveConsumerActionApp.class,
				"--section=reactiveconsumeraction",
				"--config=reactive-consumer"
		);
	}

}
