package com.perfios.doc_verifier.service;

import org.springframework.stereotype.Service;

@Service
public class MockOcrService {

    public String extractDataFromDocument(Long documentId) {
        // In a real application, this service would:
        // 1. Get the S3 key from the document metadata (using documentId).
        // 2. Download the file from S3.
        // 3. Send it to a real OCR service.
        // 4. Return the structured data.

        System.out.println("Simulating OCR data extraction for document ID: " + documentId);

        return """
                {
                  "documentId": %d,
                  "extractedFields": {
                    "accountHolder": "Jane Doe",
                    "accountNumber": "xxxx-xxxx-xxxx-1234",
                    "salaryCredited": "75000.00",
                    "currency": "INR",
                    "payPeriod": "2025-08-01 to 2025-08-31"
                  },
                  "confidenceScore": 0.95
                }
                """.formatted(documentId);
    }
}