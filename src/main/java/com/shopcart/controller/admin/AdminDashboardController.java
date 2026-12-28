package com.shopcart.controller.admin;

import com.shopcart.repository.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminDashboardController {

    private final ProductRepository productRepo;
    private final UserRepository userRepo;
    private final OrderRepository orderRepo;

    public AdminDashboardController(ProductRepository p, UserRepository u, OrderRepository o) {
        this.productRepo = p; this.userRepo = u; this.orderRepo = o;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("productCount", productRepo.count());
        model.addAttribute("userCount", userRepo.count());
        model.addAttribute("orderCount", orderRepo.count());
        model.addAttribute("revenue", orderRepo.totalRevenue());
        model.addAttribute("recentOrders", orderRepo.findTop10ByOrderByOrderIdDesc());
        return "admin/dashboard";
    }
}