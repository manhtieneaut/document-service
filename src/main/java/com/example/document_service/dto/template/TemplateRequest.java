package com.example.document_service.dto.template;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateRequest {

    private String templateContent;

    private Map<String, String> dynamicValues;

}
