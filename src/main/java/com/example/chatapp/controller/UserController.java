package com.example.chatapp.controller;

import com.example.chatapp.model.User;
import com.example.chatapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Show list of all users (optional)
    @GetMapping("/users")
    public String showAllUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";  // create users.html only if needed
    }

    // Example: View user profile
    @GetMapping("/profile")
    public String viewProfile(Model model) {
        // Add logged-in user details (optional)
        return "profile"; // create profile.html only if needed
    }

}