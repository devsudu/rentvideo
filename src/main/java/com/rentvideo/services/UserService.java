package com.rentvideo.services;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.rentvideo.dtos.UserDto;
import com.rentvideo.dtos.GetUserDto;
import com.rentvideo.dtos.SignupRequestDto;
import com.rentvideo.dtos.EmailLoginRequestDto;
import com.rentvideo.models.Token;
import com.rentvideo.models.User;
import com.rentvideo.models.enums.UserRole;
import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.exceptions.PasswordMismatchException;
import com.rentvideo.exceptions.TokenGenerationFailedException;
import com.rentvideo.exceptions.UserAlreadyPresentException;


public interface UserService extends UserDetailsService {
    User signupUser(SignupRequestDto signupRequestDto) throws UserAlreadyPresentException;

    Token loginUser(EmailLoginRequestDto emailLoginRequestDto) throws UserNotFoundException, PasswordMismatchException, TokenGenerationFailedException;

    User updateUserByEmail(GetUserDto getUserDto) throws UserNotFoundException;

    User getById(Long userId) throws UserNotFoundException;

    User getByEmail(String email) throws UserNotFoundException;

    User updateNameById(String firstName, String lastName, Long userId) throws UserNotFoundException;

    User updateNameByEmail(String firstName, String lastName, String email) throws UserNotFoundException;

    User updateUserRoleByEmail(String email, UserRole userRole) throws UserNotFoundException;
}