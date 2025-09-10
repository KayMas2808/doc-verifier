package com.perfios.doc_verifier.controller;

import com.perfios.doc_verifier.service.DocumentService;
import com.perfios.doc_verifier.service.MockOcrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    @Autowired
    private DocumentService documentService;
    @Autowired
    private MockOcrService mockOcrService;

    @PostMapping("/upload")
    @PreAuthorize("hasAuthority('ANALYST')")
    public ResponseEntity<String> uploadDocument(@RequestParam("file") MultipartFile file) {
        documentService.saveDocument(file);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body("File upload initiated. Processing will continue in the background.");
    }

    @PostMapping("/{id}/approve")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<String> approveDocument(@PathVariable Long id) {
        documentService.updateStatus(id, "APPROVED");
        return ResponseEntity.ok("Document " + id + " has been approved.");
    }

    @PostMapping("/{id}/reject")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<String> rejectDocument(@PathVariable Long id) {
        documentService.updateStatus(id, "REJECTED");
        return ResponseEntity.ok("Document " + id + " has been rejected.");
    }

    @GetMapping("/{id}/extract")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'ANALYST')")
    public ResponseEntity<String> getExtractedData(@PathVariable Long id) {
        String jsonData = mockOcrService.extractDataFromDocument(id);
        return ResponseEntity.ok(jsonData);
    }
}