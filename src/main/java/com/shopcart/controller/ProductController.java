package com.shopcart.controller;

import com.shopcart.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping("/")
	public String home() {
		return "redirect:/Products";
	}

	@GetMapping("/Products")
	public String list(Model model) {
		model.addAttribute("products", productService.findAll());
		
		
		return "Products";
	}

	@GetMapping("/product/{id}")
	public String detail(@PathVariable Integer id, Model model) {
		model.addAttribute("product", productService.findById(id));
		return "productDetail";
	}
}