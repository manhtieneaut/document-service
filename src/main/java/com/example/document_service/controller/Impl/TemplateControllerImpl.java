package com.example.document_service.controller.Impl;

import com.example.document_service.controller.TemplateController;
import com.example.document_service.dto.ApiResponse;
import com.example.document_service.dto.template.TemplateRequest;
import com.example.document_service.dto.template.TemplateResponse;
import com.example.document_service.service.TemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TemplateControllerImpl implements TemplateController {

    private final TemplateService templateService;

    @Override
    public ApiResponse<TemplateResponse> generatePdf(TemplateRequest templateRequest) {
        TemplateResponse response = templateService.generatePdf(templateRequest);
        return ApiResponse.success(response, "PDF generated");
    }
}
