package com.shopcart.controller.admin;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.shopcart.dto.ProductForm;
import com.shopcart.entity.Product;
import com.shopcart.service.ProductService;
import com.shopcart.serviceIMPL.StorageService;

@Controller
@RequestMapping("/admin/products")
@PreAuthorize("hasRole('ADMIN')")
public class AdminProductController {

    private final ProductService productService;
    private final StorageService storageService;

    public AdminProductController(ProductService p, StorageService s) {
        this.productService = p; this.storageService = s;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productService.findAll());
        return "admin/products";
    }

    @GetMapping("/add")
    public String showAdd(Model model) {
        model.addAttribute("form", new ProductForm());
        return "admin/addProduct";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute ProductForm form, RedirectAttributes ra) {
        try {
            Product p = new Product();
            p.setPName(form.getProductName());
            p.setPPrice(form.getProductPrice());
            p.setPQuantity(form.getProductQuantity());
            p.setPImage(storageService.store(form.getProductImage()));
            productService.save(p);
            ra.addFlashAttribute("success", "Product added");
            return "redirect:/admin/products";
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Failed: " + e.getMessage());
            return "redirect:/admin/products/add";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEdit(@PathVariable Integer id, Model model) {
        Product p = productService.findById(id);
        ProductForm form = new ProductForm();
        if (p != null) {
            form.setProductId(p.getPId());
            form.setProductName(p.getPName());
            form.setProductPrice(p.getPPrice());
            form.setProductQuantity(p.getPQuantity());
        }
        model.addAttribute("form", form);
        model.addAttribute("currentImage", p.getPImage());
        return "admin/editProduct";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute ProductForm form, RedirectAttributes ra) {
        try {
            Product p = productService.findById(form.getProductId());
            if (p == null) { ra.addFlashAttribute("error", "Not found"); return "redirect:/admin/products"; }
            p.setPName(form.getProductName());
            p.setPPrice(form.getProductPrice());
            p.setPQuantity(form.getProductQuantity());
            if (form.getProductImage() != null && !form.getProductImage().isEmpty()) {
                p.setPImage(storageService.store(form.getProductImage()));
            }
            productService.save(p);
            ra.addFlashAttribute("success", "Updated");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Failed: " + e.getMessage());
        }
        return "redirect:/admin/products";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Integer productId, RedirectAttributes ra) {
        try {
            productService.delete(productId);
            ra.addFlashAttribute("success", "Deleted");
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            ra.addFlashAttribute("error", "Cannot delete: product is referenced in orders/cart");
        }
        return "redirect:/admin/products";
    }
}