package com.shopcart.controller;

import com.shopcart.dto.RegisterForm;
import com.shopcart.entity.User;
import com.shopcart.service.UserService;
import org.springframework.security.authentication.DisabledException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/signIn")
    public String showLogin(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String message,
                            Model model) {
        if (error != null) model.addAttribute("error", "Invalid username or password");
        if (message != null) model.addAttribute("message", "Logged out");
        return "signIn";
    }

    @GetMapping("/signUp")
    public String showRegister(Model model) {
        model.addAttribute("form", new RegisterForm());
        return "signUp";
    }
    
    
    @GetMapping("/home")
    public String showHome(Model model) {
        model.addAttribute("form", new RegisterForm());
        return "index";
    }

    @PostMapping("/signUp")
    public String register(@ModelAttribute RegisterForm form, Model model) {
        try {
            User u = new User();
            u.setUsername(form.getUsername());
            u.setPassword(form.getPassword());
            u.setQuestion(form.getQuestion());
            u.setAnswer(form.getAnswer());
            userService.register(u);
            return "redirect:/signIn";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "signUp";
        }
    }
}