package com.example.jpiyush.kafka.scalingconsumers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class ScalingConsumersCGActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.scalingconsumers.cosumer")
	static class Consumer1 {

		static void main() {
			SpringApplication.run(Consumer1.class, "--section=scalingconsumer", "--config=01-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.scalingconsumers.cosumer")
	static class Consumer2 {

		static void main() {
			SpringApplication.run(Consumer2.class, "--section=scalingconsumer", "--config=01-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.scalingconsumers.cosumer")
	static class Consumer3 {

		static void main() {
			SpringApplication.run(Consumer3.class, "--section=scalingconsumer", "--config=01-consumer");
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.scalingconsumers.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(Producer.class, "--section=scalingconsumer", "--config=02-producer");
		}

	}

}
