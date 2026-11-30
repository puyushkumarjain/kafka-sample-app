package com.example.jpiyush.kafka.concurrency.farmework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class FrameWorkLevelConcurrencyActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.concurrency.farmework.consumer")
	static class DigitalDeliveryConsumer {

		static void main() {
			SpringApplication.run(DigitalDeliveryConsumer.class, "--section=concurrency-farmework-level", "--config=01-digital-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.concurrency.farmework.consumer")
	static class PhysicalDeliveryConsumer {

		static void main() {
			SpringApplication.run(PhysicalDeliveryConsumer.class, "--section=concurrency-farmework-level", "--config=02-physical-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.concurrency.farmework.processor")
	static class Processor {

		static void main() {
			SpringApplication.run(Processor.class, "--section=concurrency-farmework-level", "--config=03-processor");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.concurrency.farmework.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(Producer.class, "--section=concurrency-farmework-level", "--config=04-producer");
		}

	}

}
