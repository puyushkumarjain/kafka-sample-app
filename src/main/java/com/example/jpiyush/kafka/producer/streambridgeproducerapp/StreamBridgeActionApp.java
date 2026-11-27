package com.example.jpiyush.kafka.producer.streambridgeproducerapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


public class StreamBridgeActionApp {

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.producer.streambridgeproducerapp.consumer")
	static class Consumer {

		static void main() {
			SpringApplication.run(
					Consumer.class, "--section=streambridgeproduceraction", "--config=01-consumer"
			);
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.producer.streambridgeproducerapp.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(
					Producer.class, "--section=streambridgeproduceraction", "--config=02-producer"
			);
		}

	}

}
