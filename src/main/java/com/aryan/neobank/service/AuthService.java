package com.aryan.neobank.service;

import com.aryan.neobank.dto.request.LoginRequest;
import com.aryan.neobank.dto.request.RegisterRequest;
import com.aryan.neobank.dto.response.LoginResponse;
import com.aryan.neobank.dto.response.RegisterResponse;
import com.aryan.neobank.entity.User;
import com.aryan.neobank.exception.EmailAlreadyExistsException;
import com.aryan.neobank.exception.EmailNotFoundException;
import com.aryan.neobank.exception.InvalidCredentialsException;
import com.aryan.neobank.exception.PhoneNumberAlreadyExistsException;
import com.aryan.neobank.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    //injected via constructor injection by Spring
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    //Register
    //Business Validation
    public RegisterResponse register(RegisterRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            throw new EmailAlreadyExistsException("Email already registered");
        }

        if(userRepository.existsByPhoneNumber(request.getPhoneNumber())){
            throw new PhoneNumberAlreadyExistsException("Phone number already registered");
        }

        //create Entity
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .passwordHash(
                        passwordEncoder.encode(request.getPassword())
                )
                .build();

        User savedUser = userRepository.save(user);

        return RegisterResponse.builder()
                .userId(savedUser.getId())
                .firstName(savedUser.getFirstName())
                .email(savedUser.getEmail())
                .build();

    }

    public LoginResponse login(LoginRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new EmailNotFoundException("Email not registered"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())){
            throw new InvalidCredentialsException("Invalid password");
        }

        String accessToken = jwtService.generateToken(user);

        System.out.println("Token: " + accessToken);
        System.out.println("Valid: "+ jwtService.isTokenValid(accessToken));
        System.out.println("User ID: " + jwtService.extractUserId(accessToken));

        return LoginResponse.builder()
                .userId(user.getId())
                .firstName(user.getFirstName())
                .accessToken(accessToken)
                .build();
    }
}
