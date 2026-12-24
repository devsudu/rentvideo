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
import com.rentvideo.models.enums.UserRole;

@Data
@NoArgsConstructor
public class UserDto {
    private Long userId;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private UserRole userRole;
    // private String password;
    private Date createdAt;
    private Date updatedAt;

    private UserDto(User user) throws UserNotFoundException{
        if(user == null) throw new UserNotFoundException("User not found exception");
        this.userId = user.getUserId();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.userName = user.getUsername();
        this.email = user.getEmail();
        this.userRole = user.getUserRole();
        // this.password = user.getPassword();
    }

    public static UserDto from(User user) throws UserNotFoundException{
        return new UserDto(user);
    }

    public boolean validateUser() throws RequiredParamException{
        if(this.firstName == null || this.firstName.isBlank()) throw new RequiredParamException("firstName is required param");
        this.firstName = this.firstName.trim();
        if(this.lastName == null || this.lastName.isBlank()) throw new RequiredParamException("lastName is required param");
        this.lastName = this.lastName.trim();

        if(this.userName == null || this.userName.isBlank()) throw new RequiredParamException("userName is required param");
        this.userName = this.userName.trim();

        if(this.email == null || this.email.isBlank()) throw new RequiredParamException("email is required param");
        this.email = this.email.trim();

        return true;
    }
}
