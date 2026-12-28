package com.shopcart.controller.admin;

import com.shopcart.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/users")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) { this.userService = userService; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/users";
    }

    @PostMapping("/block")
    public String block(@RequestParam Integer userId) {
        userService.blockUser(userId);
        return "redirect:/admin/users?success=blocked";
    }

    @PostMapping("/unblock")
    public String unblock(@RequestParam Integer userId) {
        userService.unblockUser(userId);
        return "redirect:/admin/users?success=unblocked";
    }
}