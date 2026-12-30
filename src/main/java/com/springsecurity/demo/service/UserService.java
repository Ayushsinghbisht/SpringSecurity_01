package com.springsecurity.demo.service;

import com.springsecurity.demo.DTO.UserDTO;
import com.springsecurity.demo.entity.User;
import com.springsecurity.demo.repository.UserRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final PasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();
    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
//        this.passwordEncoder = passwordEncoder;
    }

    public void register(UserDTO userDTO) {

        // Check whether username already exists
        if (userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        // Convert DTO into User entit
        User user = new User();

        user.setUsername(userDTO.getUsername());

        // Hash password before saving
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));

        // Save user in database
        userRepository.save(user);
    }
}