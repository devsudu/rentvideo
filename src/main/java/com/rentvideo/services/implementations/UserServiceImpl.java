package com.rentvideo.services.implementations;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.rentvideo.dtos.UserDto;
import com.rentvideo.dtos.GetUserDto;
import com.rentvideo.dtos.SignupRequestDto;
import com.rentvideo.dtos.EmailLoginRequestDto;
import com.rentvideo.models.Token;
import com.rentvideo.models.User;
import com.rentvideo.models.Video;
import com.rentvideo.models.enums.UserRole;
import com.rentvideo.repositories.UserRepository;
import com.rentvideo.services.TokenService;
import com.rentvideo.services.UserService;
import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.exceptions.UserAlreadyPresentException;
import com.rentvideo.exceptions.PasswordMismatchException;
import com.rentvideo.exceptions.TokenGenerationFailedException;

import org.springframework.context.annotation.Lazy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;


@Service
public class UserServiceImpl implements UserService {

    // @Autowired
    // private UserRepository userRepository;
    // @Autowired
    // @Lazy
    // private PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, TokenService tokenService){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    @Override
    public User signupUser(SignupRequestDto signupRequestDto) throws UserAlreadyPresentException {
        boolean isEmail = signupRequestDto.getEmail().isEmpty() ? false : true;
        if (userRepository.existsByEmail(signupRequestDto.getEmail()) || userRepository.existsByUserName(signupRequestDto.getUserName())) {
            throw new UserAlreadyPresentException("Email or username already exists");
        }

        User userToSave = User.builder()
            .setUserName(signupRequestDto.getUserName())
            .setEmail(signupRequestDto.getEmail())
            .setPassword(passwordEncoder.encode(signupRequestDto.getPassword()))
            .build();

        return userRepository.save(userToSave);
    }

    @Override
    public Token loginUser(EmailLoginRequestDto emailLoginRequestDto) throws UserNotFoundException, PasswordMismatchException, TokenGenerationFailedException {
        User fetchedUser = getByEmail(emailLoginRequestDto.getEmail());
        if(!passwordEncoder.matches(emailLoginRequestDto.getPassword(), fetchedUser.getPassword())){
            throw new PasswordMismatchException("Wrong password pls user correct credentials");
        }
        Token token = tokenService.createToken(fetchedUser);
        return token;
    }

    @Override
    public User updateUserByEmail(GetUserDto getUserDto) throws UserNotFoundException {
        if (!userRepository.existsByEmail(getUserDto.getEmail())) {
            throw new UserNotFoundException("Email does not exists, please register");
        }
        User fetchedUser = getByEmail(getUserDto.getEmail());
        
        User userToSave = User.builder()
            .setSavedFields(fetchedUser)
            .setFirstName(getUserDto.getFirstName())
            .setLastName(getUserDto.getLastName())
            .build();

        return userRepository.save(userToSave);
    }

    @Override
    public User getById(Long userId) throws UserNotFoundException{
        return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User with id "+userId+" does not exists"));
    }

    @Override
    public User getByEmail(String email) throws UserNotFoundException{
        return userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException("User with email "+email+" does not exists"));
    }

    @Override
    public User updateNameById(String firstName, String lastName, Long userId) throws UserNotFoundException {
        User fetchedUser = getById(userId);
        User userToSave = User.builder()
            .setSavedFields(fetchedUser)
            .setFirstName(firstName)
            .setLastName(lastName)
            .build();
        return userRepository.save(userToSave);
    }

    @Override
    public User updateNameByEmail(String firstName, String lastName, String email) throws UserNotFoundException {
        User fetchedUser = getByEmail(email);
        User userToSave = User.builder()
            .setSavedFields(fetchedUser)
            .setFirstName(firstName)
            .setLastName(lastName)
            .build();
        return userRepository.save(userToSave);
    }

    @Override
    public User updateUserRoleByEmail(String email, UserRole userRole) throws UserNotFoundException {
        User fetchedUser = getByEmail(email);
        User userToSave = User.builder()
            .setSavedFields(fetchedUser)
            .setUserRole(userRole)
            .build();
        return userRepository.save(userToSave);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        return org.springframework.security.core.userdetails.User.builder()
            .username(user.getEmail())
            .password(user.getPassword())
            // .setAuthorities(Collections.emptyList())
            .authorities(new SimpleGrantedAuthority(user.getUserRole().toString()))
            .build();
    }
    
}
