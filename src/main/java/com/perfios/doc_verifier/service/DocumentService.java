package com.perfios.doc_verifier.service;

import com.perfios.doc_verifier.entity.FinancialDocument;
import com.perfios.doc_verifier.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
public class DocumentService {

    @Autowired
    private S3Service s3Service;

    @Autowired
    private DocumentRepository documentRepository;

    @Async
    public void saveDocument(MultipartFile file) {
        if (file.isEmpty() || !("application/pdf".equals(file.getContentType()))) {
            throw new IllegalArgumentException("Invalid file. Please upload a non-empty PDF.");
        }

        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            String s3Key = username + "/" + System.currentTimeMillis() + "_" + file.getOriginalFilename();

            s3Service.uploadFile(s3Key, file.getInputStream(), file.getSize());

            FinancialDocument doc = new FinancialDocument();
            doc.setFileName(file.getOriginalFilename());
            doc.setFileType(file.getContentType());
            doc.setSize(file.getSize());
            doc.setS3Key(s3Key);
            doc.setStatus("UPLOADED");
            doc.setUploadedBy(username);
            doc.setUploadTimestamp(LocalDateTime.now());

            documentRepository.save(doc);

        } catch (IOException e) {
            // Log the error
            throw new RuntimeException("Failed to save file.", e);
        }
    }

    public FinancialDocument updateStatus(Long id, String status) {
        FinancialDocument doc = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found with ID: " + id));

        if (!("APPROVED".equals(status) || "REJECTED".equals(status))) {
            throw new IllegalArgumentException("Status must be either APPROVED or REJECTED.");
        }

        doc.setStatus(status);
        return documentRepository.save(doc);
    }
}