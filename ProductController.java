package com.example.shop.controller;

import com.example.shop.entity.Products;
import com.example.shop.repository.ProductsRepository;
import com.example.shop.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductController {

    @Autowired
    ProductsRepository productsRepository;

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public String getAllProducts(Model model){
        List<Products> products = productService.getAllProducts();
        model.addAttribute("products",products);
        return "products";
    }

    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable Integer id,
                                Model model,
                                HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("product",
                productsRepository.findById(id).orElse(null));
        return "product-detail";
    }

    @GetMapping("/products/search")
    public String search(@RequestParam String keyword, Model model){
        List<Products> products = productService.search(keyword);
        model.addAttribute("products",products);
        return "products";
    }

}