package com.perfios.doc_verifier.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@EnableAsync
public class AsyncConfig {
    // This class enables Spring's asynchronous method execution capability.
    // The @EnableAsync annotation on the main class is sufficient,
    // but this separate class is good practice for organizing configuration.
}