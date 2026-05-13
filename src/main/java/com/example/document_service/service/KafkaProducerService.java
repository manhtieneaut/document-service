package com.example.document_service.service;

public interface KafkaProducerService {
    void send(String key, String payload);
}
