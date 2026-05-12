package com.example.document_service.dto.contract;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractGenerationResponse {
    private Long contractId;
    private String templateName;
    private String customerId;
    private String customerName;
    private LocalDateTime createdAt;
}
