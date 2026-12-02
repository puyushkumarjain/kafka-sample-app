package com.example.jpiyush.kafka.sampleapp.testbinder;

import com.example.jpiyush.kafka.sampleapp.SampleAppActionRunner;
import com.example.jpiyush.kafka.sampleapp.dto.DigitalDelivery;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.messaging.support.MessageBuilder;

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
        this.inputDestination.send(message, DIGITAL_DELIVERY);
        Assertions.assertTrue(output.getOut().contains("received: " + digitalDelivery));
    }

}
