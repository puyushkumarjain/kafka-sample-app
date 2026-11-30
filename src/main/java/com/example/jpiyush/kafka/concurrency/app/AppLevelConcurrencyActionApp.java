package com.example.jpiyush.kafka.concurrency.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class AppLevelConcurrencyActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.concurrency.app.consumer")
	static class DigitalDeliveryConsumer {

		static void main() {
			SpringApplication.run(DigitalDeliveryConsumer.class, "--section=concurrency-app-level",
					"--config=01-digital-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.concurrency.app.consumer")
	static class PhysicalDeliveryConsumer {

		static void main() {
			SpringApplication.run(PhysicalDeliveryConsumer.class, "--section=concurrency-app-level",
					"--config=02-physical-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.concurrency.app.processor")
	static class Processor {

		static void main() {
			SpringApplication.run(Processor.class, "--section=concurrency-app-level",
					"--config=03-processor", "--processing.mode=unordered"); //--processing.mode=ordered
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.concurrency.app.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(Producer.class, "--section=concurrency-app-level", "--config=04-producer");
		}

	}

}
