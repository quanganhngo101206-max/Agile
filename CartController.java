package com.example.shop.controller;

import com.example.shop.entity.Cart;
import com.example.shop.entity.Products;
import com.example.shop.entity.Users;
import com.example.shop.service.CartService;
import com.example.shop.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    // ================= VIEW CART =================
    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model){

        Users user = (Users) session.getAttribute("user");

        if(user == null){
            return "redirect:/login";
        }

        List<Cart> carts = cartService.getCartByUser(user.getId());

        double total = 0;

        for(Cart c : carts){
            total += c.getQuantity() * c.getProduct().getPrice();
        }

        model.addAttribute("carts",carts);
        model.addAttribute("total",total);

        return "cart";
    }

    // ================= ADD TO CART =================
    @GetMapping("/cart/add/{productId}")
    public String addToCart(
            @PathVariable Integer productId,
            HttpSession session
    ){

        Users user = (Users) session.getAttribute("user");

        if(user == null){
            return "redirect:/login";
        }

        Products product = productService.getProductById(productId);

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(1);

        cartService.addToCart(cart);

        return "redirect:/cart";
    }

    // ================= DELETE CART =================
    @GetMapping("/cart/delete/{id}")
    public String deleteCart(@PathVariable Integer id){

        cartService.deleteCart(id);

        return "redirect:/cart";
    }

}