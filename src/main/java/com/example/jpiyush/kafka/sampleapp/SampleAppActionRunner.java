package com.example.jpiyush.kafka.sampleapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class SampleAppActionRunner {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.sampleapp.consumer")
	public static class DigitalDeliveryConsumer {

		static void main() {
			SpringApplication.run(DigitalDeliveryConsumer.class, "--section=sampleapp", "--config=01-digital-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.sampleapp.consumer")
	public static class PhysicalDeliveryConsumer {

		static void main() {
			SpringApplication.run(PhysicalDeliveryConsumer.class, "--section=sampleapp", "--config=02-physical-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.sampleapp.processor")
	public static class Processor {

		static void main() {
			SpringApplication.run(Processor.class, "--section=sampleapp", "--config=03-processor");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.sampleapp.producer")
	public static class Producer {

		static void main() {
			SpringApplication.run(Producer.class, "--section=sampleapp", "--config=04-producer");
		}

	}

}
