package com.example.jpiyush.kafka.producer.reactiveproducerapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class ReactiveProducerActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.producer.reactiveproducerapp.consumer")
	static class Consumer {

		static void main() {
			SpringApplication.run(
					Consumer.class, "--section=reactiveproduceraction", "--config=01-consumer"
			);
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.producer.reactiveproducerapp.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(
					Producer.class, "--section=reactiveproduceraction", "--config=02-producer"
			);
		}

	}

}
