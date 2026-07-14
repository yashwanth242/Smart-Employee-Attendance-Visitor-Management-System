package com.example.attendance.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.attendance.entity.User;
import com.example.attendance.repository.UserRepository;
import com.example.attendance.security.JwtUtil;

@Service
public class UserService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // Register User
    public User saveUser(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }


    // Find User
    public User findByUsername(String username) {

        return userRepository.findByUsername(username)
                .orElse(null);
    }


    // Login and Generate JWT Token
    public String login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElse(null);


        if (user != null &&
                passwordEncoder.matches(password, user.getPassword())) {

            return jwtUtil.generateToken(username);
        }


        return "Invalid Username or Password";
    }
}