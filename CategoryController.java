package com.example.shop.controller;

import com.example.shop.repository.CategoryRepository;
import com.example.shop.repository.ProductsRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CategoryController {

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    ProductsRepository productsRepository;

    @GetMapping("/category/{id}")
    public String viewCategory(@PathVariable Integer id,
                               Model model,
                               HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        model.addAttribute("products",
                productsRepository.);

        return "products";
    }
}
