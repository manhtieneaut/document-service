package com.example.document_service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TemplateControllerApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateAndReadTemplate() throws Exception {
        String createBody = objectMapper.writeValueAsString(Map.of(
                "name", "Lease Template",
                "templateContent", "Hello @value(customer_name), signed on @value(contract_date)."
        ));

        mockMvc.perform(post("/api/templates")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").isNumber())
                .andExpect(jsonPath("$.data.placeholders", hasItem("customer_name")))
                .andExpect(jsonPath("$.data.placeholders", hasItem("contract_date")));

        mockMvc.perform(get("/api/templates"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].name").value("Lease Template"));

        mockMvc.perform(get("/api/templates/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.name").value("Lease Template"));
    }

    @Test
    void shouldGeneratePdfFromTemplate() throws Exception {
        String generateBody = objectMapper.writeValueAsString(Map.of(
                "templateContent", "Customer: @value(customer_name)",
                "dynamicValues", Map.of("customer_name", "Alice")
        ));

        mockMvc.perform(post("/api/templates/generate-pdf")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(generateBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.fileName").value("generated-document.pdf"))
                .andExpect(jsonPath("$.data.renderedContent").value("Customer: Alice"))
                .andExpect(jsonPath("$.data.pdfBase64", not(emptyString())))
                .andExpect(jsonPath("$.data.unresolvedPlaceholders").isEmpty());
    }
}