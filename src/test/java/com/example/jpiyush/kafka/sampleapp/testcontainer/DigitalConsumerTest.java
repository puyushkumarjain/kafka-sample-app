package com.example.jpiyush.kafka.sampleapp.testcontainer;

import com.example.jpiyush.kafka.sampleapp.SampleAppActionRunner;
import com.example.jpiyush.kafka.sampleapp.dto.DigitalDelivery;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.messaging.support.MessageBuilder;

import java.time.Duration;

@ExtendWith(OutputCaptureExtension.class)
@SpringBootTest(
        classes = SampleAppActionRunner.DigitalDeliveryConsumer.class,
        properties = {
                "section=sampleapp",
                "config=01-digital-consumer"
        }
)
class DigitalConsumerTest extends AbstractTest {

    @Test
    public void digitalConsumer(CapturedOutput output) {
        var digitalDelivery = new DigitalDelivery(1, "sam@gmail.com");
        var message = MessageBuilder.withPayload(digitalDelivery).build();
        this.streamBridge.send(DIGITAL_DELIVERY, message);
        Awaitility.await()
                  .atMost(Duration.ofSeconds(5))
                  .untilAsserted(() -> Assertions.assertTrue(output.getOut().contains("received: " + digitalDelivery)));
    }

}
