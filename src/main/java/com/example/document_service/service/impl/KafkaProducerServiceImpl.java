package com.example.document_service.service.impl;

import com.example.document_service.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerServiceImpl implements KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${app.kafka.topic:document-events}")
    private String topic;

    @Value("${app.kafka.mock-enabled:true}")
    private boolean mockEnabled;

    @Override
    public void send(String key, String payload) {
        if (mockEnabled) {
            log.info("[MOCK MODE] Accepted message for topic={} with key={} and payload={}", topic, key, payload);
            return;
        }

        try {
            kafkaTemplate.send(topic, key, payload).get(5, TimeUnit.SECONDS);
            log.info("Published message to topic={} with key={}", topic, key);
        } catch (Exception ex) {
            throw new IllegalStateException("Kafka broker unavailable or topic is missing", ex);
        }
    }
}
