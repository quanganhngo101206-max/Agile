package com.example.shop.controller;

import com.example.shop.entity.Products;
import com.example.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public String adminProducts(Model model){

        model.addAttribute("products",productService.getAllProducts());

        return "admin/products";

    }

    @GetMapping("/create")
    public String createForm(Model model){

        model.addAttribute("product",new Products());

        return "admin/create-product";

    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id){

        productService.delete(id);

        return "redirect:/admin/products";

    }

    @PostMapping("/save")
    public String save(Products product,
                       @RequestParam("imageFile") MultipartFile file) {

        if (!file.isEmpty()) {
            try {
                String uploadDir = "src/main/resources/static/images/";
                String fileName = file.getOriginalFilename();

                Path path = Paths.get(uploadDir + fileName);
                Files.write(path, file.getBytes());

                product.setImage(fileName);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        productService.save(product);

        return "redirect:/admin/products";
    }

}
