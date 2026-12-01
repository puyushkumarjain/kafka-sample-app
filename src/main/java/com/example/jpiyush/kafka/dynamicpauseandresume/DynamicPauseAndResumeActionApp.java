package com.example.jpiyush.kafka.dynamicpauseandresume;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

public class DynamicPauseAndResumeActionApp {

	@EnableScheduling
	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.dynamicpauseandresume.consumer")
	static class Consumer {

		static void main() {
			SpringApplication.run(
					Consumer.class, "--section=dynamicpauseandresume", "--config=01-consumer"
			);
		}

	}

	@SpringBootApplication(scanBasePackages = "com.example.jpiyush.kafka.dynamicpauseandresume.producer")
	static class Producer {

		static void main() {
			SpringApplication.run(
					Producer.class, "--section=dynamicpauseandresume", "--config=02-producer"
			);
		}

	}

}
