// Package declaration
package com.example.demo.security;

import java.util.Base64;
import java.util.Map;
import org.springframework.boot.json.JsonParserFactory;

/**
 * JWTHelper is a utility class for decoding JWT tokens.
 * JWT format: header.payload.signature
 * 
 * This example focuses on decoding the payload (claims).
 */
public class JWTHelper {

    /**
     * parseClaims decodes the Base64 payload part of JWT into a Map
     * of claims (key-value pairs).
     */
    public static Map<String, Object> parseClaims(String base64Payload) {
        // Decode Base64 string
        String json = new String(Base64.getDecoder().decode(base64Payload));

        // Parse JSON string into Map
        return JsonParserFactory.getJsonParser().parseMap(json);
    }

    /**
     * create is a wrapper for parseClaims.
     */
    public static Map<String, Object> create(String base64Payload) {
        return parseClaims(base64Payload);
    }

    /**
     * debug prints the decoded JWT claims to the console for inspection.
     */
    public static Map<String, Object> debug(String base64Payload) {
        Map<String, Object> claims = parseClaims(base64Payload);
        System.out.println("Decoded JWT Claims: " + claims);
        return claims;
    }
}
