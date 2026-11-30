package com.example.jpiyush.kafka.routing.dynamic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

public class DynamicRoutingActionApp {


	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.routing.dynamic.consumer")
	static class DigitalDeliveryConsumer {

		static void main() {
			SpringApplication.run(DigitalDeliveryConsumer.class, "--section=dynamicrouting", "--config=01-digital-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.routing.dynamic.consumer")
	static class FedExConsumer {

		static void main() {
			SpringApplication.run(FedExConsumer.class, "--section=dynamicrouting", "--config=02-fedex-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.routing.dynamic.consumer")
	static class USPSConsumer {

		static void main() {
			SpringApplication.run(USPSConsumer.class, "--section=dynamicrouting", "--config=03-usps-consumer");
		}

	}

	@EnableScheduling
	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.routing.dynamic.processor")
	static class Processor {

		static void main() {
			SpringApplication.run(Processor.class, "--section=dynamicrouting", "--config=04-processor");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.routing.dynamic.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(Producer.class, "--section=dynamicrouting", "--config=05-producer");
		}

	}

}
