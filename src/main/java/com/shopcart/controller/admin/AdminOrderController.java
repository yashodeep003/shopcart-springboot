package com.shopcart.controller.admin;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.shopcart.entity.Order;
import com.shopcart.repository.OrderRepository;

@Controller
@RequestMapping("/admin/orders")
@PreAuthorize("hasRole('ADMIN')")
public class AdminOrderController {

	private final OrderRepository orderRepository;

	public AdminOrderController(OrderRepository o) {
		this.orderRepository = o;
	}

	@GetMapping
	public String list(Model model) {
	    List<Order> orders = orderRepository.findAllByOrderByOrderIdDesc();   // ← THIS LINE

	    BigDecimal totalRevenue = orders.stream()
	            .map(Order::getTotalAmount)
	            .filter(java.util.Objects::nonNull)
	            .reduce(BigDecimal.ZERO, BigDecimal::add);

	    long processingCount = orders.stream()
	            .filter(o -> "PROCESSING".equals(o.getOrderStatus())).count();
	    // ... etc

	    model.addAttribute("orders", orders);
	    model.addAttribute("totalRevenue", totalRevenue);
	    model.addAttribute("processingCount", processingCount);
	    // ... etc
	    return "admin/orders";
	}

	@PostMapping("/updateStatus")
	public String updateStatus(@RequestParam Integer orderId, @RequestParam String status) {
		orderRepository.findById(orderId).ifPresent(o -> {
			o.setOrderStatus(status);
			orderRepository.save(o);
		});
		return "redirect:/admin/orders?success=updated";
	}
}