// Package declaration
package com.example.demo.security;

import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * JWTUserService is a simple example of a service that handles user details
 * for JWT authentication. 
 * 
 * In production, you would fetch users from a database or external system.
 */
@Service  // Marks this as a Spring-managed service bean
public class JWTUserService {

    /**
     * loadUserByUsername returns user details for Spring Security
     * when authenticating.
     */
    public UserDetails loadUserByUsername(String username) {
        // Dummy user for example purposes
        return User.withUsername(username)
                .password("{noop}password") // {noop} = plain text password (not secure!)
                .roles("USER")              // Assigns ROLE_USER
                .build();
    }

    /**
     * generateToken creates a dummy JWT token.
     * In real apps, use io.jsonwebtoken or similar libraries to sign the token.
     */
    public String generateToken(String username) {
        return "dummy-jwt-token-for-" + username;
    }

    /**
     * validateToken checks if a token is valid.
     * Here, just checks if it starts with "dummy-jwt-token-for-"
     */
    public boolean validateToken(String token) {
        return token.startsWith("dummy-jwt-token-for-");
    }
}
