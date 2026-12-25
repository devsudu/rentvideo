package com.rentvideo.controllers;

import com.rentvideo.dtos.UserDto;
import com.rentvideo.dtos.GetUserDto;
import com.rentvideo.dtos.SignupRequestDto;
import com.rentvideo.dtos.TokenDto;
import com.rentvideo.dtos.EmailLoginRequestDto;
import com.rentvideo.exceptions.PasswordMismatchException;
import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.exceptions.TokenGenerationFailedException;
import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.exceptions.UserAlreadyPresentException;
import com.rentvideo.models.Token;
import com.rentvideo.models.User;
import com.rentvideo.models.enums.UserRole;
import com.rentvideo.services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/sign-up")
    public ResponseEntity<UserDto> signupUser(@RequestBody SignupRequestDto signupRequestDto) throws RequiredParamException, UserNotFoundException, UserAlreadyPresentException{
        signupRequestDto.validateDto();
        User newUser = userService.signupUser(signupRequestDto);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenDto> loginUser(@RequestBody EmailLoginRequestDto emailloginRequestDto) throws RequiredParamException, UserNotFoundException, UserNotFoundException, PasswordMismatchException, TokenGenerationFailedException{
        emailloginRequestDto.validateDto();
        Token savedToken = userService.loginUser(emailloginRequestDto);
        TokenDto tokenDtoRes = TokenDto.from(savedToken);
        return new ResponseEntity<TokenDto>(tokenDtoRes, HttpStatus.CREATED);
    }

    @PostMapping
    public ResponseEntity<UserDto> updateUserByEmail(@RequestBody GetUserDto getGserDto) throws RequiredParamException, UserNotFoundException{
        getGserDto.validateGetUserDto();
        User newUser = userService.updateUserByEmail(getGserDto);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<UserDto> getUserById(@RequestParam("id") Long userId) throws UserNotFoundException{

        User user = userService.getById(userId);
        UserDto userDtoRes = UserDto.from(user);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @GetMapping("/greet")
    public String greet() throws RequiredParamException, UserNotFoundException{
        return "hello greetings!";
    }

    @PatchMapping("/userId/{user-id}")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<UserDto> updateNameById(@RequestParam("firstName") String firstName, @RequestParam("lastName") String lastName, @PathVariable("user-id") Long userId) throws RequiredParamException, UserNotFoundException{
        User newUser = userService.updateNameById(firstName, lastName, userId);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/email/{email}")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<UserDto> updateNameByEmail(@RequestParam("firstName") String firstName, @RequestParam("lastName") String lastName, @PathVariable("email") String email) throws RequiredParamException, UserNotFoundException{
        User newUser = userService.updateNameByEmail(firstName, lastName, email);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/email/{email}/admin")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<UserDto> grantAdminPermissionByEmail(@PathVariable("email") String email) throws RequiredParamException, UserNotFoundException{
        User newUser = userService.updateUserRoleByEmail(email, UserRole.ROLE_ADMIN);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/email/{email}/revoke")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<UserDto> revokeAdminPermissionByEmail(@PathVariable("email") String email) throws RequiredParamException, UserNotFoundException{
        User newUser = userService.updateUserRoleByEmail(email, UserRole.ROLE_CUSTOMER);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }
}