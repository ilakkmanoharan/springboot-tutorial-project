// Package declaration
package com.example.demo.websocket;

// Import statements for WebSocket and STOMP configuration
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * WebSocketConfig sets up WebSocket + STOMP messaging in Spring Boot.
 * 
 * STOMP = Simple (or Streaming) Text Oriented Messaging Protocol.
 * Spring provides a nice abstraction for messaging with WebSockets.
 */
@Configuration  // Marks this as a configuration bean
@EnableWebSocketMessageBroker  // Enables WebSocket + STOMP messaging
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    /**
     * registerStompEndpoints defines the endpoint that clients will use
     * to establish a WebSocket connection.
     * 
     * SockJS fallback allows older browsers that don't support WebSockets
     * to connect using other protocols like HTTP long-polling.
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/websocket-example") // URL clients connect to
                .setAllowedOriginPatterns("*")    // Allow all origins (CORS)
                .withSockJS();                    // Enable SockJS fallback
    }

    /**
     * configureMessageBroker defines how messages are routed.
     */
    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Messages whose destination starts with "/topic" go to a simple in-memory broker
        config.enableSimpleBroker("/topic");

        // Messages whose destination starts with "/app" are routed to @MessageMapping methods
        config.setApplicationDestinationPrefixes("/app");
    }
}
