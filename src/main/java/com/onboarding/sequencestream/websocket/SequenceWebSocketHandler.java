package com.onboarding.sequencestream.websocket;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.onboarding.sequencestream.model.SequenceData;
import com.onboarding.sequencestream.service.SequenceService;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * WebSocket handler that streams sequence data to connected clients.
 * Sends a new sequence every second to all connected clients.
 */
@Component
public class SequenceWebSocketHandler extends TextWebSocketHandler {

    private final SequenceService sequenceService;
    private final ObjectMapper objectMapper;
    private final Set<WebSocketSession> sessions = ConcurrentHashMap.newKeySet();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public SequenceWebSocketHandler(SequenceService sequenceService) {
        this.sequenceService = sequenceService;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.findAndRegisterModules(); // Register modules for LocalDateTime serialization
        startSequenceStreaming();
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        System.out.println("New WebSocket connection established. Session ID: " + session.getId());
        System.out.println("Total active connections: " + sessions.size());
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.remove(session);
        System.out.println("WebSocket connection closed. Session ID: " + session.getId());
        System.out.println("Total active connections: " + sessions.size());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        // Echo back a confirmation message
        String payload = message.getPayload();
        System.out.println("Received message from client: " + payload);
        session.sendMessage(new TextMessage("Server received: " + payload));
    }

    /**
     * Starts streaming sequence data to all connected clients.
     * Generates a new sequence every second.
     */
    private void startSequenceStreaming() {
        scheduler.scheduleAtFixedRate(() -> {
            if (!sessions.isEmpty()) {
                try {
                    SequenceData sequenceData = sequenceService.generateNextSequence();
                    String json = objectMapper.writeValueAsString(sequenceData);
                    
                    // Send to all connected clients
                    sessions.forEach(session -> {
                        if (session.isOpen()) {
                            try {
                                session.sendMessage(new TextMessage(json));
                            } catch (IOException e) {
                                System.err.println("Error sending message to session " + session.getId() + ": " + e.getMessage());
                            }
                        }
                    });
                    
                    System.out.println("Streamed sequence #" + sequenceData.getSequenceNumber() + 
                                     " to " + sessions.size() + " client(s)");
                } catch (Exception e) {
                    System.err.println("Error generating/streaming sequence: " + e.getMessage());
                }
            }
        }, 1, 1, TimeUnit.SECONDS);
    }
}

