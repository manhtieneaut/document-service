package com.example.document_service.dto.template;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractTemplateResponse {
    private Long id;
    private String name;
    private String templateContent;
    private Set<String> placeholders;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}