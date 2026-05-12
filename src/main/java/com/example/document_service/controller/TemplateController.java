package com.example.document_service.controller;

import com.example.document_service.dto.ApiResponse;
import com.example.document_service.dto.template.TemplateRequest;
import com.example.document_service.dto.template.TemplateResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/templates")
public interface TemplateController {

    @PostMapping("/generate-pdf")
    ApiResponse<TemplateResponse> generatePdf(@RequestBody TemplateRequest templateRequest);
}

