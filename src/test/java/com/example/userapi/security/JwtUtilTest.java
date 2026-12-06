package com.example.userapi.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JwtUtilTest {

    @Test
    void generateAndValidateTokenExtractsUsername() {
        String token = JwtUtil.generateToken("isaac");

        assertTrue(JwtUtil.validateToken(token));
        assertEquals("isaac", JwtUtil.extractUsername(token));
    }

    @Test
    void validateTokenReturnsFalseForMalformedToken() {
        assertFalse(JwtUtil.validateToken("not.a.valid.jwt"));
    }
}
