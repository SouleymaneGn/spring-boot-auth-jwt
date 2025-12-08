package com.souleymane.spring_boot_auth_jwt.services;

import com.souleymane.spring_boot_auth_jwt.dtos.LoginUserDto;
import com.souleymane.spring_boot_auth_jwt.dtos.RegisterUserDto;
import com.souleymane.spring_boot_auth_jwt.models.User;
import com.souleymane.spring_boot_auth_jwt.repositories.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            UserRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User signup(RegisterUserDto input) {
        User user = User.builder()
                .fullName(input.getFullName())
                .email(input.getEmail())
                .password(passwordEncoder.encode(input.getPassword()))
                .build();

        return userRepository.save(user);
    }

    public User authenticate(LoginUserDto input) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                           input.getEmail(),
                            input.getPassword()
                    )
            );
        } catch (Exception e) {
            System.out.println("AUTH ERROR: " + e.getMessage());
            throw e;
        }

        return userRepository.findByEmail(input.getEmail())
                .orElseThrow();
    }
}