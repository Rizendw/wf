package com.mountblue.wellfoundclone.controller;

import com.mountblue.wellfoundclone.model.User;
import com.mountblue.wellfoundclone.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "signup";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String email, @RequestParam String password,@RequestParam String fullName) {
        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        user.setUsername(fullName);
        userService.createUser(user);
        return "redirect:/login";
    }
}
