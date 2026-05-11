package com.example.document_service.controller;

import com.example.document_service.dto.ApiResponse;
import com.example.document_service.dto.template.ContractTemplateRequest;
import com.example.document_service.dto.template.ContractTemplateResponse;
import com.example.document_service.dto.template.TemplateRequest;
import com.example.document_service.dto.template.TemplateResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/api/templates")
public interface TemplateController {

    @PostMapping
    ApiResponse<ContractTemplateResponse> createTemplate(@RequestBody ContractTemplateRequest request);

    @GetMapping("/{id}")
    ApiResponse<ContractTemplateResponse> getTemplate(@PathVariable Long id);

    @GetMapping
    ApiResponse<List<ContractTemplateResponse>> listTemplates();

    @PostMapping("/generate-pdf")
    ApiResponse<TemplateResponse> generatePdf(@RequestBody TemplateRequest templateRequest);
}

