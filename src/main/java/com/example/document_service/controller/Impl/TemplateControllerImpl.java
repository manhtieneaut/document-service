package com.example.document_service.controller.Impl;

import com.example.document_service.controller.TemplateController;
import com.example.document_service.dto.ApiResponse;
import com.example.document_service.dto.template.ContractTemplateRequest;
import com.example.document_service.dto.template.ContractTemplateResponse;
import com.example.document_service.dto.template.TemplateRequest;
import com.example.document_service.dto.template.TemplateResponse;
import com.example.document_service.service.TemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TemplateControllerImpl implements TemplateController {

    private final TemplateService templateService;

    @Override
    public ApiResponse<ContractTemplateResponse> createTemplate(ContractTemplateRequest request) {
        ContractTemplateResponse response = templateService.createTemplate(request);
        return ApiResponse.success(response, "Template created");
    }

    @Override
    public ApiResponse<ContractTemplateResponse> getTemplate(Long id) {
        ContractTemplateResponse response = templateService.getTemplate(id);
        return ApiResponse.success(response, "Template loaded");
    }

    @Override
    public ApiResponse<List<ContractTemplateResponse>> listTemplates() {
        List<ContractTemplateResponse> response = templateService.listTemplates();
        return ApiResponse.success(response, "Templates loaded");
    }

    @Override
    public ApiResponse<TemplateResponse> generatePdf(TemplateRequest templateRequest) {
        TemplateResponse response = templateService.generatePdf(templateRequest);
        return ApiResponse.success(response, "PDF generated");
    }
}
