package com.rentvideo.config.security;

import java.util.Base64;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.MacAlgorithm;


@Configuration
public class AppConfig{

    @Bean
    PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Value("${SECRET_KEY:I2pu/qvC6id1GyzQzJeRaXwFnFvfzod37l+0nxK0uW4=}")
    private String encodedKey;

    // @Bean
    // public SecretKey generateSecretKey() {
    //     MacAlgorithm macAlgorithm = Jwts.SIG.HS256;
    //     SecretKey secretKey = macAlgorithm.key().build();

    //     // Convert the SecretKey to a Base64 encoded string for storage
    //     String encodedKey = Base64.getEncoder().encodeToString(secretKey.getEncoded());
    //     System.out.println("Generated Secret Key (Base64 encoded): " + encodedKey);
    //     return secretKey;
    // }

    @Bean
    public SecretKey fetchSecretKey() {
        if (encodedKey == null || encodedKey.isEmpty()) {
            throw new IllegalArgumentException("JWT_SECRET_KEY environment variable not set.");
        }
        byte[] decodedKey = Base64.getDecoder().decode(encodedKey);
        return Keys.hmacShaKeyFor(decodedKey);
    }
}
