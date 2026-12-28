package com.shopcart.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.shopcart.entity.CartItem;
import com.shopcart.service.CartService;
import com.shopcart.service.UserService;

@Controller
@RequestMapping("/cart")
public class CartController {

	private final CartService cartService;
	private final UserService userService;

	public CartController(CartService cartService, UserService userService) {
		this.cartService = cartService;
		this.userService = userService;
	}

	private Integer uid(Authentication auth) {
		return userService.findUserIdByUsername(auth.getName());
	}

	@GetMapping
	public String view(Authentication auth, Model model) {
	    Integer userId = uid(auth);
	    List<CartItem> cart = cartService.getCartForUser(userId);

	    BigDecimal subtotal = cart.stream()
	            .map(CartItem::getSubtotal)          // returns BigDecimal
	            .reduce(BigDecimal.ZERO, BigDecimal::add);

	    // Shipping rule — adjust to your business logic
	    BigDecimal shipping;
	    if (subtotal.compareTo(BigDecimal.ZERO) == 0) {
	        shipping = BigDecimal.ZERO;
	    } else if (subtotal.compareTo(new BigDecimal("500")) >= 0) {
	        shipping = BigDecimal.ZERO;              // free over ₹500
	    } else {
	        shipping = new BigDecimal("40");
	    }

	    BigDecimal tax = subtotal
	            .multiply(new BigDecimal("0.05"))
	            .setScale(2, RoundingMode.HALF_UP);

	    BigDecimal total = subtotal.add(shipping).add(tax);

	    model.addAttribute("cart", cart);
	    model.addAttribute("cartCount", cartService.getCartCount(userId));
	    model.addAttribute("subtotal", subtotal);
	    model.addAttribute("shipping", shipping);
	    model.addAttribute("tax", tax);
	    model.addAttribute("total", total);
	    
	    
	    System.out.println(">>> CartController.view() CALLED — subtotal will be computed");
	    return "cart";
	}

	@PostMapping("/add")
	public String add(Authentication auth, @RequestParam Integer productId,
			@RequestParam(defaultValue = "1") Integer quantity) {
		cartService.addToCart(uid(auth), productId, quantity);
		return "redirect:/Products?success=added";
	}

	@PostMapping("/buyNow")
	public String buyNow(Authentication auth, @RequestParam Integer productId,
			@RequestParam(defaultValue = "1") Integer quantity) {
		cartService.addToCart(uid(auth), productId, quantity);
		return "redirect:/cart";
	}

	@PostMapping("/update")
	public String update(Authentication auth, @RequestParam Integer productId, @RequestParam Integer quantity) {
		cartService.updateQuantity(uid(auth), productId, quantity);
		return "redirect:/cart";
	}

	@PostMapping("/remove")
	public String remove(Authentication auth, @RequestParam Integer productId) {
		cartService.removeFromCart(uid(auth), productId);
		return "redirect:/cart";
	}
}