package com.rentvideo.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.models.User;

@Data
@NoArgsConstructor
public class EmailLoginRequestDto {
    private String email;
    private String password;

    private EmailLoginRequestDto(User user) throws UserNotFoundException{
        if(user == null) throw new UserNotFoundException("User not found exception");
        this.email = user.getEmail();
        this.password = user.getPassword();
    }

    public boolean validateDto() throws RequiredParamException{
        if(this.email == null || this.email.isBlank()) throw new RequiredParamException("email is required param");
        this.email = this.email.trim();

        if(this.password == null || this.password.isBlank()) throw new RequiredParamException("password number is required param");
        this.password = this.password.trim();

        return true;
    }
}
