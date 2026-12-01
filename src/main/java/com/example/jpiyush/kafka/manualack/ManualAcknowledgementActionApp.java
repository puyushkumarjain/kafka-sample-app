package com.example.jpiyush.kafka.manualack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ManualAcknowledgementActionApp {

	static void main() {
		SpringApplication.run(ManualAcknowledgementActionApp.class, "--section=manualack", "--config=01-consumer");
	}

}
