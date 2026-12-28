package com.shopcart.controller;

import com.shopcart.entity.Order;
import com.shopcart.repository.OrderRepository;
import com.shopcart.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/orders")
public class CustomerOrderController {

    private final OrderRepository orderRepository;
    private final UserService userService;

    public CustomerOrderController(OrderRepository orderRepository, UserService userService) {
        this.orderRepository = orderRepository;
        this.userService = userService;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public String list(Authentication auth, Model model) {
        Integer uid = userService.findUserIdByUsername(auth.getName());
        List<Order> orders = orderRepository.findByUserIdWithItems(uid);
        // Force-initialize items for each order (in case @EntityGraph isn't enough)
        orders.forEach(o -> o.getItems().size());
        model.addAttribute("orders", orders);
        return "orders";
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public String detail(@PathVariable Integer id, Authentication auth, Model model) {
        Integer uid = userService.findUserIdByUsername(auth.getName());
        Order order = orderRepository.findByIdWithItems(id).orElse(null);
        if (order == null || !order.getUserId().equals(uid)) {
            return "redirect:/orders";   // prevents IDOR: user can't view others' orders
        }
        order.getItems().size();
        model.addAttribute("order", order);
        return "orderDetails";
    }

    @PostMapping("/cancel")
    public String cancel(@RequestParam Integer orderId, Authentication auth) {
        Integer uid = userService.findUserIdByUsername(auth.getName());
        orderRepository.findById(orderId).ifPresent(o -> {
            if (o.getUserId().equals(uid)
                && ("PROCESSING".equals(o.getOrderStatus()) || "PENDING".equals(o.getOrderStatus()))) {
                o.setOrderStatus("CANCELLED");
                orderRepository.save(o);
            }
        });
        return "redirect:/orders?success=cancelled";
    }
}