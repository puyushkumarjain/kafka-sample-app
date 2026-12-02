package com.example.jpiyush.kafka.simpleconsumeraction;

import com.example.jpiyush.kafka.consumer.simpleconsumeraction.SimpleConsumerActionApp;
import org.springframework.boot.SpringApplication;

public class TestKafkaSampleApplication {

	public static void main(String[] args) {
		SpringApplication.from(SimpleConsumerActionApp::main).with(TestcontainersConfiguration.class).run(args);
	}

}
