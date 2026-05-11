package com.example.document_service.service.impl;

import com.example.document_service.dto.template.ContractTemplateRequest;
import com.example.document_service.dto.template.ContractTemplateResponse;
import com.example.document_service.dto.template.TemplateRequest;
import com.example.document_service.dto.template.TemplateResponse;
import com.example.document_service.entity.ContractTemplate;
import com.example.document_service.repository.ContractTemplateRepository;
import com.example.document_service.service.TemplateService;
import com.example.document_service.util.PdfExporterUtil;
import com.example.document_service.util.PlaceholderParserUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Base64;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TemplateServiceImpl implements TemplateService {

    private final ContractTemplateRepository contractTemplateRepository;
    private final PlaceholderParserUtil placeholderParserUtil;
    private final PdfExporterUtil pdfExporterUtil;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public ContractTemplateResponse createTemplate(ContractTemplateRequest request) {
        Set<String> placeholders = placeholderParserUtil.parseKeys(request.getTemplateContent());
        ContractTemplate entity = ContractTemplate.builder()
                .name(request.getName())
                .templateContent(request.getTemplateContent())
                .placeholdersJson(writePlaceholders(placeholders))
                .build();

        ContractTemplate saved = contractTemplateRepository.save(entity);
        return mapToResponse(saved, placeholders);
    }

    @Override
    @Transactional(readOnly = true)
    public ContractTemplateResponse getTemplate(Long id) {
        ContractTemplate template = contractTemplateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Template not found: " + id));
        return mapToResponse(template, readPlaceholders(template.getPlaceholdersJson()));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContractTemplateResponse> listTemplates() {
        return contractTemplateRepository.findAll().stream()
                .map(template -> mapToResponse(template, readPlaceholders(template.getPlaceholdersJson())))
                .toList();
    }

    @Override
    public TemplateResponse generatePdf(TemplateRequest request) {
        Set<String> missingKeys = placeholderParserUtil.findMissingKeys(
                request.getTemplateContent(),
                request.getDynamicValues()
        );

        String renderedContent = placeholderParserUtil.renderTemplate(
                request.getTemplateContent(),
                request.getDynamicValues()
        );

        byte[] pdfBytes = pdfExporterUtil.exportText("Generated Document", renderedContent);
        String pdfBase64 = Base64.getEncoder().encodeToString(pdfBytes);

        return new TemplateResponse(
                "generated-document.pdf",
                renderedContent,
                pdfBase64,
                missingKeys
        );
    }

    private ContractTemplateResponse mapToResponse(ContractTemplate template, Set<String> placeholders) {
        return ContractTemplateResponse.builder()
                .id(template.getId())
                .name(template.getName())
                .templateContent(template.getTemplateContent())
                .placeholders(placeholders)
                .createdAt(template.getCreatedAt())
                .updatedAt(template.getUpdatedAt())
                .build();
    }

    private String writePlaceholders(Set<String> placeholders) {
        try {
            return objectMapper.writeValueAsString(placeholders);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Cannot serialize placeholders", e);
        }
    }

    private Set<String> readPlaceholders(String placeholdersJson) {
        if (placeholdersJson == null || placeholdersJson.isBlank()) {
            return Collections.emptySet();
        }

        try {
            return objectMapper.readValue(placeholdersJson, new TypeReference<LinkedHashSet<String>>() { });
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Cannot deserialize placeholders", e);
        }
    }
}