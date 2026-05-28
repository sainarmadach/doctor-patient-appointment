package com.example.Doctor.MVC.Service;

import com.example.Doctor.MVC.Entity.User;
import com.example.Doctor.MVC.Repository.UserRepository;
import com.example.Doctor.MVC.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // Register new user
    public String register(User user) {

        // Check if email already exists
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return "Email already registered!";
        }

        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Save user to DB
        userRepository.save(user);

        return "User registered successfully!";
    }

    // Login user
    public String login(String email, String password) {

        // Find user by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // Check password matches
        if (!passwordEncoder.matches(password, user.getPassword())) {
            return "Invalid password!";
        }

        // Generate and return JWT token
        return jwtUtil.generateToken(email, user.getRole().name());
    }
}