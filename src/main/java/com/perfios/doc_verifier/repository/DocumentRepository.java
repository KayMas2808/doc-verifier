package com.perfios.doc_verifier.repository;

import com.perfios.doc_verifier.entity.FinancialDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<FinancialDocument, Long> {
}