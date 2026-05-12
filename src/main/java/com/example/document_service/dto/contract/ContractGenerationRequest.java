package com.example.document_service.dto.contract;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractGenerationRequest {
    private String templateName;
    private String customerId;
    private String customerName;
    private Map<String, String> customerData;
}
