package com.example.jpiyush.kafka.routing.contentbased;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class ContentBasedRoutingActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.routing.contentbased.consumer")
	static class DigitalDeliveryConsumer {

		static void main() {
			SpringApplication.run(DigitalDeliveryConsumer.class, "--section=contentbasedrouting", "--config=01-digital-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.routing.contentbased.consumer")
	static class PhysicalDeliveryConsumer {

		static void main() {
			SpringApplication.run(PhysicalDeliveryConsumer.class, "--section=contentbasedrouting", "--config=02-physical-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.routing.contentbased.processor")
	static class Processor {

		static void main() {
			SpringApplication.run(Processor.class, "--section=contentbasedrouting", "--config=03-processor");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.routing.contentbased.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(Producer.class, "--section=contentbasedrouting", "--config=04-producer");
		}

	}

}
