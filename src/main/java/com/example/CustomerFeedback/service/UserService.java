package com.example.CustomerFeedback.service;

import com.example.CustomerFeedback.dto.LoginDTO;
import com.example.CustomerFeedback.dto.UserRegistrationDTO;
import com.example.CustomerFeedback.entity.User;
import com.example.CustomerFeedback.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User register(UserRegistrationDTO dto) {
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match");
        }
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User(null, dto.getUsername(), dto.getEmail(), dto.getPassword(), "USER");
        return userRepository.save(user);
    }

    public User login(LoginDTO dto) {
        return userRepository.findByUsername(dto.getUsername())
                .filter(u -> u.getPassword().equals(dto.getPassword()))
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
