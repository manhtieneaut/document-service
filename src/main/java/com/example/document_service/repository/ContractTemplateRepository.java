package com.example.document_service.repository;

import com.example.document_service.entity.ContractTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContractTemplateRepository extends JpaRepository<ContractTemplate, Long> {
}