package com.example.jpiyush.kafka.multinode.faulttolerance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class FaultToleranceActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.multinode.faulttolerance.consumer")
	static class Consumer {

		static void main() {
			SpringApplication.run(
					Consumer.class, "--section=faulttolerance", "--config=01-consumer"
			);
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.multinode.faulttolerance.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(
					Producer.class, "--section=faulttolerance", "--config=02-producer"
			);
		}

	}

}
