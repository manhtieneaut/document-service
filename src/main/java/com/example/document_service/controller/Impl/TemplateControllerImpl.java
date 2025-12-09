package com.example.document_service.controller.Impl;

import com.example.document_service.controller.TemplateController;
import com.example.document_service.dto.ApiResponse;
import com.example.document_service.dto.template.TemplateRequest;
import com.example.document_service.dto.template.TemplateResponse;

public class TemplateControllerImpl implements TemplateController {

    @Override
    public ApiResponse<TemplateResponse> generatePdf(TemplateRequest templateRequest) {
        return null;
    }
}
