package com.rentvideo.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rentvideo.exceptions.TokenGenerationFailedException;
import com.rentvideo.models.Token;
import com.rentvideo.models.User;
import com.rentvideo.repositories.TokenRepository;
import com.rentvideo.services.JwtService;
import com.rentvideo.services.TokenService;

@Service
public class TokenServiceImpl implements TokenService {

    private TokenRepository tokenRepository;
    private JwtService jwtService;

    public TokenServiceImpl(TokenRepository tokenRepository, JwtService jwtService){
        this.tokenRepository = tokenRepository;
        this.jwtService = jwtService;
    }
    
    @Override
    public Token createToken(User user) throws TokenGenerationFailedException {
        String token = jwtService.generateToken(user);
        if(token.isBlank() || token.isEmpty()) throw new TokenGenerationFailedException("Failed to generate token");
        Token tokenToSave = Token.builder()
                                    .setToken(token)
                                    .setUser(user)
                                    .build();
        
        return tokenRepository.save(tokenToSave);
    }

    @Override
    public List<Token> getAllTokenByUser(Long userId){
        List<Token> tokens = tokenRepository.findAllTokenByUser_userId(userId);
        return tokens;
    }
}
