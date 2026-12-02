package com.example.jpiyush.kafka.simpleconsumeraction;

import com.example.jpiyush.kafka.consumer.simpleconsumeraction.SimpleConsumerActionApp;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(
		classes = SimpleConsumerActionApp.class,
		properties = {
				"section=simpleconsumeraction",
				"config=simple-consumer"
		}
)
class KafkaSampleApplicationTests {

	@Test
	void contextLoads() {
	}

}
