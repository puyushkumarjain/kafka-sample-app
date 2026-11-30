package com.example.jpiyush.kafka.processor.reactiveprocessor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class ReactiveProcessorActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.processor.reactiveprocessor.consumer")
	static class Consumer {

		static void main() {
			SpringApplication.run(Consumer.class, "--section=reactiveprocessor", "--config=01-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.processor.reactiveprocessor.processor")
	static class Processor {

		static void main() {
			SpringApplication.run(Processor.class, "--section=reactiveprocessor", "--config=05-notification-processor");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.processor.reactiveprocessor.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(Producer.class, "--section=reactiveprocessor", "--config=02-producer");
		}

	}

}
