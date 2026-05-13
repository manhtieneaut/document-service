package com.example.document_service.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@ConditionalOnProperty(name = "app.kafka.mock-enabled", havingValue = "false")
public class KafkaConsumerListener {

    @KafkaListener(topics = "${app.kafka.topic:document-events}", groupId = "${spring.kafka.consumer.group-id:document-service-group}")
    public void consume(String message) {
        log.info("Consumed message from Kafka: {}", message);
    }
}
