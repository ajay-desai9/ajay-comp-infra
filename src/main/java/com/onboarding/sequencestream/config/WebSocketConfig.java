package com.onboarding.sequencestream.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import com.onboarding.sequencestream.websocket.SequenceWebSocketHandler;

/**
 * Configuration class for WebSocket support.
 * Registers WebSocket endpoints and handlers.
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final SequenceWebSocketHandler sequenceWebSocketHandler;

    public WebSocketConfig(SequenceWebSocketHandler sequenceWebSocketHandler) {
        this.sequenceWebSocketHandler = sequenceWebSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        // Register the WebSocket endpoint at /ws/sequences
        // Allow all origins for simplicity (can be restricted in production)
        registry.addHandler(sequenceWebSocketHandler, "/ws/sequences")
                .setAllowedOrigins("*");
    }
}

