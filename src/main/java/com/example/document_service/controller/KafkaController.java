package com.example.document_service.controller;

import com.example.document_service.dto.ApiResponse;
import com.example.document_service.dto.KafkaMessageRequest;
import com.example.document_service.dto.KafkaPublishResponse;
import com.example.document_service.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/kafka")
@RequiredArgsConstructor
public class KafkaController {

    private final KafkaProducerService kafkaProducerService;

    @Value("${app.kafka.topic:document-events}")
    private String topic;

    @PostMapping("/publish")
    public ResponseEntity<ApiResponse<KafkaPublishResponse>> publish(@RequestBody KafkaMessageRequest request) {
        try {
            kafkaProducerService.send(request.getKey(), request.getMessage());
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(ApiResponse.error(503, ex.getMessage()));
        }

        KafkaPublishResponse response = KafkaPublishResponse.builder()
                .topic(topic)
                .key(request.getKey())
                .message(request.getMessage())
                .publishedAt(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(ApiResponse.success(response, "Kafka message published successfully"));
    }
}
