package com.example.document_service.dto.template;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateResponse {
	private String fileName;
	private String renderedContent;
	private String pdfBase64;
	private Set<String> unresolvedPlaceholders;
}
