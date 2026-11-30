package com.example.jpiyush.kafka.processor.simpleprocessor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class SimpleProcessorActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.processor.simpleprocessor.consumer")
	static class Consumer {

		static void main() {
			SpringApplication.run(Consumer.class, "--section=simpleprocessor", "--config=01-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.processor.simpleprocessor.processor")
	static class Processor {

		static void main() {
			SpringApplication.run(Processor.class, "--section=simpleprocessor", "--config=05-notification-processor");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.processor.simpleprocessor.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(Producer.class, "--section=simpleprocessor", "--config=02-producer");
		}

	}

}
