package com.shopcart.controller;

import com.shopcart.service.CartService;
import com.shopcart.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAdvice {

    private final CartService cartService;
    private final UserService userService;

    public GlobalModelAdvice(CartService cartService, UserService userService) {
        this.cartService = cartService;
        this.userService = userService;
    }

    @ModelAttribute("cartCount")
    public Integer cartCount(Authentication auth) {
        if (auth == null || !auth.isAuthenticated()) {
            return 0;
        }
        try {
            Integer userId = userService.findUserIdByUsername(auth.getName());
            return cartService.getCartCount(userId);
        } catch (Exception e) {
            return 0;
        }
    }
}