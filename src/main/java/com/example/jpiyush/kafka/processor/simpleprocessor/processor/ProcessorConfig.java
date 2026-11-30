package com.example.jpiyush.kafka.processor.simpleprocessor.processor;

import com.example.jpiyush.kafka.processor.simpleprocessor.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;

import java.util.List;
import java.util.UUID;
import java.util.function.Function;

@Configuration
public class ProcessorConfig {

    private static final Logger log = LoggerFactory.getLogger(ProcessorConfig.class);

    @Bean // 1-to-1 mapping
    public Function<Order, Payment> paymentProcessor() {
        return order -> {
            UUID paymentId = UUID.randomUUID();
            log.info("paymentProcessor: Creating Payment Processor for order {}", paymentId);
            return new Payment(order.id(), order.amount(), paymentId);
        };
    }

    @Bean // 1-to-0/1: filter - spring cloud stream drops the message on null
    public Function<Order, Shipment> shipmentProcessor() {

        return order -> {
            log.info("shipmentProcessor: order received for order {} and type {}", order.id(), order.productType());

            if (ProductType.PHYSICAL.equals(order.productType())) {
                return new Shipment(order.id(), "FEDEX-" + order.id());
            }
            return null;
        };
    }

    @Bean // 1-to-N mapping
    public Function<Order, List<Message<Notification>>> notificationProcessor() {
        return order -> {
            log.info("notificationProcessor: order received for order {} and type {}", order.id(), order.productType());

            return List.of(
                    MessageBuilder.withPayload(createSMSNotification(order)).build(),
                    MessageBuilder.withPayload(createEmailNotification(order)).build()
            );
        };
    }

    private Notification createSMSNotification(Order order) {
        return new Notification(order.id(), NotificationChannel.SMS, String.valueOf(9_000_000_000L + order.customerId()));
    }

    private Notification createEmailNotification(Order order) {
        return new Notification(order.id(), NotificationChannel.EMAIL, "user.%d@gmail.com".formatted(order.customerId()));
    }

}
