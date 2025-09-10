package com.perfios.doc_verifier.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}