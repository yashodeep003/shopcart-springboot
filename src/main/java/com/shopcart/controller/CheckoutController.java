package com.shopcart.controller;

import com.shopcart.dto.CheckoutForm;
import com.shopcart.entity.CartItem;
import com.shopcart.service.CartService;
import com.shopcart.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    private final CartService cartService;
    private final UserService userService;

    public CheckoutController(CartService cartService, UserService userService) {
        this.cartService = cartService;
        this.userService = userService;
    }

    @GetMapping
    public String show(Authentication auth, Model model) {
        Integer uid = userService.findUserIdByUsername(auth.getName());
        List<CartItem> cart = cartService.getCartForUser(uid);
        if (cart.isEmpty()) return "redirect:/Products";

        BigDecimal subtotal = cart.stream().map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal shipping = subtotal.compareTo(new BigDecimal("500")) >= 0
                ? BigDecimal.ZERO : new BigDecimal("50");
        BigDecimal tax = subtotal.multiply(new BigDecimal("0.05"));
        BigDecimal total = subtotal.add(shipping).add(tax);

        model.addAttribute("cart", cart);
        model.addAttribute("subtotal", subtotal);
        model.addAttribute("shipping", shipping);
        model.addAttribute("tax", tax);
        model.addAttribute("total", total);
        model.addAttribute("form", new CheckoutForm());
        return "checkout";
    }

    /**
     * Form submission — stores shipping info in session, redirects to /payment/process.
     * Replaces the old CheckoutServlet.
     */
    @PostMapping
    public String submit(@ModelAttribute CheckoutForm form,
                         HttpSession session,
                         Authentication auth) {
        // Optional: validate phone/pincode formats server-side
        session.setAttribute("checkoutForm", form);
        return "redirect:/payment/process";
    }
}