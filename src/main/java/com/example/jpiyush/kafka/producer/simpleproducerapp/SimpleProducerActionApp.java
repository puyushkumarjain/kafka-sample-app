package com.example.jpiyush.kafka.producer.simpleproducerapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class SimpleProducerActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.producer.simpleproducerapp.consumer")
	static class Consumer {

		static void main() {
			SpringApplication.run(
					Consumer.class, "--section=simpleproduceraction", "--config=03-message-consumer"
			);
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.producer.simpleproducerapp.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(
					Producer.class, "--section=simpleproduceraction", "--config=04-message-producer"
			);
		}

	}

}
