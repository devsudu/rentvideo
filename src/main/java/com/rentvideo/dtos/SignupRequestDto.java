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
public class SignupRequestDto {
    private String userName;
    private String email;
    private String password;

    // private SignupRequestDto(User user) throws UserNotFoundException{
    //     if(user == null) throw new UserNotFoundException("User not found exception");
    //     this.userName = user.getUsername();
    //     this.email = user.getEmail();
    //     this.password = user.getPassword();
    // }

    public boolean validateDto() throws RequiredParamException{
        if(this.email.isBlank() && this.userName.isBlank()) throw new RequiredParamException("userName or email is required param");
        this.userName = this.userName.trim();

        if(this.password == null || this.password.isBlank()) throw new RequiredParamException("password number is required param");
        this.password = this.password.trim();

        return true;
    }
}
