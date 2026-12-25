package com.rentvideo.services;

import java.util.List;

import com.rentvideo.exceptions.TokenGenerationFailedException;
import com.rentvideo.models.Token;
import com.rentvideo.models.User;

public interface TokenService {
    Token createToken(User user) throws TokenGenerationFailedException;

    List<Token> getAllTokenByUser(Long userId);
}
