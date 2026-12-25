package com.rentvideo.services;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.rentvideo.models.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;

@Service
public class JwtServiceImpl implements JwtService {

    private final SecretKey secretKey;

    public JwtServiceImpl(SecretKey secretKey){
        this.secretKey = secretKey;
    }

    @Override
    public String generateToken(User fetchedUser) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("email", fetchedUser.getEmail());
        claims.put("username", fetchedUser.getUsername());
        claims.put("role", fetchedUser.getUserRole());
        claims.put("iss", "sudu.com");
        Long expirtyAt = System.currentTimeMillis() + (2 * 60 * 1000);
        claims.put("exp", expirtyAt);

        String token = Jwts.builder()
                        .claims(claims)
                        .subject(fetchedUser.getUsername())
                        .issuer("sudu.com")
                        .issuedAt(new Date(System.currentTimeMillis()))
                        .expiration(new Date(System.currentTimeMillis() + (4 * 60 * 1000L)))
                        .signWith(secretKey)
                        .compact();
        return token;
    }

    // public String extractUsername(String token){
    //     JwtParser jwtParser = Jwts.parser().verifyWith(secretKey).build();
    //     Claims claims = jwtParser.parseSignedClaims(token).getPayload();
    //     String username = (String) claims.get("username");
    //     return username;
    // }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        // Expiration is already checked inside extractAllClaims()!
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey) // Verifies signature AND throws ExpiredJwtException if expired
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    
}
