package com.bookstore.onlinebookstore.controller;

import com.bookstore.onlinebookstore.model.User;
import com.bookstore.onlinebookstore.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // REGISTER API
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {

        return userRepository.save(user);
    }

    // LOGIN API
    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {

        User existingUser =
                userRepository.findByUserEmail(user.getUserEmail());

        // User not found
        if(existingUser == null) {

            return "User Not Found";
        }

        // Password correct
        if(existingUser.getUserPassword()
                .equals(user.getUserPassword())) {

            return "Login Successful";
        }

        // Wrong password
        return "Invalid Password";
    }
}