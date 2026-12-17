
package com.inventory.product.service;

import com.inventory.product.dto.RegisterRequest;
import com.inventory.product.dto.LoginRequest;
import com.inventory.product.dto.AuthResponse;

import com.inventory.product.entity.AppUser;
import com.inventory.product.entity.Role;
import com.inventory.product.repository.UserRepository;
import com.inventory.product.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public String register(RegisterRequest request) {

        if (userRepository.existsByUsername(
                request.getUsername())) {

            throw new IllegalArgumentException(
                    "Username already exists"
            );
        }

        if (request.getPassword()
                .getBytes(StandardCharsets.UTF_8)
                .length > 72) {

            throw new IllegalArgumentException(
                    "Password exceeds BCrypt byte limit"
            );
        }

        AppUser user = new AppUser(

                request.getUsername(),

                passwordEncoder.encode(
                        request.getPassword()
                ),

                Role.USER
        );

        userRepository.save(user);

        return "User registered successfully";
    }

    public AuthResponse login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(

                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        String token =
                jwtService.generateToken(userDetails);

        return new AuthResponse(token);
    }
}
