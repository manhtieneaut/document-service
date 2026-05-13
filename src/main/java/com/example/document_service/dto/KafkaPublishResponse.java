package com.example.document_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KafkaPublishResponse {
    private String topic;
    private String key;
    private String message;
    private LocalDateTime publishedAt;
}
