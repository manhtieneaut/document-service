package com.example.document_service.service;

import com.example.document_service.dto.template.ContractTemplateRequest;
import com.example.document_service.dto.template.ContractTemplateResponse;
import com.example.document_service.dto.template.TemplateRequest;
import com.example.document_service.dto.template.TemplateResponse;

import java.util.List;

public interface TemplateService {
    ContractTemplateResponse createTemplate(ContractTemplateRequest request);

    ContractTemplateResponse getTemplate(Long id);

    List<ContractTemplateResponse> listTemplates();

    TemplateResponse generatePdf(TemplateRequest request);
}