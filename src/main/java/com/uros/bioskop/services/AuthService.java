package com.uros.bioskop.services;

import com.uros.bioskop.dtos.UserDTO;
import com.uros.bioskop.entities.UserEntity;
import com.uros.bioskop.repositories.UserRepo;
import com.uros.bioskop.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public UserEntity register(UserDTO dto) {
        if (userRepo.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }

        UserEntity user = new UserEntity();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setFirstName(dto.getFirstName() != null ? dto.getFirstName() : "John");
        user.setLastName(dto.getLastName() != null ? dto.getLastName() : "Doe");
        user.setEmail(dto.getEmail() != null ? dto.getEmail() : "test@example.com");
        user.setPhoneNumber(dto.getPhone() != null ? dto.getPhone() : "000000000");
        user.setAddress("Default Address");

        return userRepo.save(user);
    }

    public String login(String username, String password) {
        UserEntity user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        Set<String> roles = user.getRoles()
                .stream()
                .map(role -> role.getName())
                .collect(Collectors.toSet());

        return jwtUtil.generateToken(user.getUsername(), roles);
    }
}
