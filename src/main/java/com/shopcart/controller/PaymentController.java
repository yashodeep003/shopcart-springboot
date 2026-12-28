package com.shopcart.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.shopcart.dto.CheckoutForm;
import com.shopcart.dto.PaymentForm;
import com.shopcart.entity.CartItem;
import com.shopcart.entity.Order;
import com.shopcart.service.CartService;
import com.shopcart.service.PaymentService;
import com.shopcart.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/payment")
public class PaymentController {

	private final PaymentService paymentService;
	private final UserService userService;
	private final CartService cartService;


	public PaymentController(PaymentService paymentService, UserService userService, CartService cartService) {
		super();
		this.paymentService = paymentService;
		this.userService = userService;
		this.cartService = cartService;
	}

	@PostMapping
	public String saveShipping(@ModelAttribute CheckoutForm form, HttpSession session) {
		session.setAttribute("checkoutForm", form);
		return "redirect:/payment/process";
	}

	/*
	 * @GetMapping("/process") public String showPayment(Model model) {
	 * model.addAttribute("paymentForm", new PaymentForm()); return "payment"; }
	 */

	@PostMapping("/process")
	public String process(@ModelAttribute PaymentForm paymentForm, Authentication auth, HttpSession session,
			Model model) {
		CheckoutForm shipping = (CheckoutForm) session.getAttribute("checkoutForm");
		if (shipping == null)
			return "redirect:/checkout";

		Integer uid = userService.findUserIdByUsername(auth.getName());
		Order order = paymentService.placeOrder(uid, auth.getName(), shipping, paymentForm.getPaymentMethod());

		session.removeAttribute("checkoutForm");
		model.addAttribute("order", order);
		return "confirmation";
	}
	
	
	@GetMapping("/process")
	public String showPayment(Authentication auth, HttpSession session, Model model) {
	    CheckoutForm shipping = (CheckoutForm) session.getAttribute("checkoutForm");
	    if (shipping == null) return "redirect:/checkout";

	    Integer uid = userService.findUserIdByUsername(auth.getName());
	    List<CartItem> cart = cartService.getCartForUser(uid);
	    if (cart.isEmpty()) return "redirect:/Products";

	    BigDecimal subtotal = cart.stream().map(CartItem::getSubtotal)
	            .reduce(BigDecimal.ZERO, BigDecimal::add);
	    BigDecimal shippingCharge = subtotal.compareTo(new BigDecimal("500")) >= 0
	            ? BigDecimal.ZERO : new BigDecimal("50");
	    BigDecimal tax = subtotal.multiply(new BigDecimal("0.05"));
	    BigDecimal total = subtotal.add(shippingCharge).add(tax);

	    model.addAttribute("paymentForm", new PaymentForm());
	    model.addAttribute("shipping", shipping);
	    model.addAttribute("subtotal", subtotal);
	    model.addAttribute("shippingCharge", shippingCharge);
	    model.addAttribute("tax", tax);
	    model.addAttribute("totalAmount", total);
	    return "payment";
	}
}