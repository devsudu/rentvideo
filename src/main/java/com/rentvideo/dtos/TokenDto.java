package com.rentvideo.dtos;

import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.models.Token;

import lombok.Data;

@Data
public class TokenDto {
    private Long tokenId;
    private String token;
    private UserDto userDto;

    private TokenDto(Token token) throws UserNotFoundException{
        this.tokenId = token.getTokenId();
        this.token = token.getToken();
        this.userDto = UserDto.from(token.getUser());
    }

    public static TokenDto from(Token token) throws UserNotFoundException{
        return new TokenDto(token);
    }
}
