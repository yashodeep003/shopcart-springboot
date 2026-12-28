package com.shopcart.controller;

import com.shopcart.entity.User;
import com.shopcart.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    private final UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String profile(Authentication auth, Model model) {
        User u = userService.findByUsername(auth.getName());
        model.addAttribute("user", u);
        return "profile";
    }
}