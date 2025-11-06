package com.onboarding.sequencestream;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class.
 * This application demonstrates WebSocket streaming and REST API concepts.
 * 
 * Features:
 * - WebSocket endpoint that streams sequence numbers with random strings
 * - REST API to query sequence data
 * 
 * Access the application at:
 * - WebSocket: ws://localhost:8080/ws/sequences
 * - REST API: http://localhost:8080/api/sequences
 */
@SpringBootApplication
public class SequenceStreamApplication {

    public static void main(String[] args) {
        SpringApplication.run(SequenceStreamApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("Sequence Stream Application Started!");
        System.out.println("========================================");
        System.out.println("WebSocket endpoint: ws://localhost:8080/ws/sequences");
        System.out.println("REST API endpoint: http://localhost:8080/api/sequences");
        System.out.println("========================================\n");
    }
}

