package com.example.jpiyush.kafka.processor.reactiveprocessor.processor;

import com.example.jpiyush.kafka.processor.reactiveprocessor.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;

import java.util.UUID;
import java.util.function.Function;

@Configuration
public class ReactiveProcessorConfig {

    private static final Logger log = LoggerFactory.getLogger(ReactiveProcessorConfig.class);

    @Bean // 1-to-1 mapping
    public Function<Flux<Order>, Flux<Payment>> paymentProcessor() {
        return flux -> {
            UUID paymentId = UUID.randomUUID();
            log.info("paymentProcessor: Creating Payment Processor for order {}", paymentId);
            return flux.map(order -> new Payment(order.id(), order.amount(), paymentId));
        };
    }

    @Bean // 1-to-0/1: filter
    public Function<Flux<Order>, Flux<Shipment>> shipmentProcessor() {
        return flux -> flux.filter(order -> ProductType.PHYSICAL.equals(order.productType()))
                .map(order -> {
                    log.info("notificationProcessor: order received for order {} and type {}", order.id(), order.productType());
                    return new Shipment(order.id(), "FEDEX-" + order.id());
                });
    }

    @Bean // 1-to-N mapping
    public Function<Flux<Order>, Flux<Notification>> notificationProcessor() {
        return flux -> flux.flatMap(order -> {
            log.info("notificationProcessor: order received for order {} and type {}", order.id(), order.productType());
            return Flux.just(
                    createSMSNotification(order),
                    createEmailNotification(order)
            );
        });
    }

    private Notification createSMSNotification(Order order) {
        return new Notification(order.id(), NotificationChannel.SMS, String.valueOf(9_000_000_000L + order.customerId()));
    }

    private Notification createEmailNotification(Order order) {
        return new Notification(order.id(), NotificationChannel.EMAIL, "user.%d@gmail.com".formatted(order.customerId()));
    }

}
