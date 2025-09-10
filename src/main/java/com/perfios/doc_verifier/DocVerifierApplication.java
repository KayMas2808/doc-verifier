package com.perfios.doc_verifier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class DocVerifierApplication {

	public static void main(String[] args) {
		SpringApplication.run(DocVerifierApplication.class, args);
	}

}