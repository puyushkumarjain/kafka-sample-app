package com.example.jpiyush.kafka.multinode.batchprocessing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class BatchProcessingActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.multinode.batchprocessing.consumer")
	static class Consumer {

		static void main() {
			SpringApplication.run(
					Consumer.class, "--section=batchprocessing", "--config=01-consumer"
			);
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.multinode.batchprocessing.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(
					Producer.class, "--section=batchprocessing", "--config=02-producer"
			);
		}

	}

}
