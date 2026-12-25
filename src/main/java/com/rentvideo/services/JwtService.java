package com.rentvideo.services;

import org.springframework.security.core.userdetails.UserDetails;

import com.rentvideo.models.User;

public interface JwtService {
    String generateToken(User fetchedUser);

    String extractUsername(String token);

    boolean isTokenValid(String token, UserDetails userDetails);
}
