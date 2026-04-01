package com.example.shop.controller;

import com.example.shop.entity.Cart;
import com.example.shop.entity.Orders;
import com.example.shop.entity.Users;
import com.example.shop.service.CartService;
import com.example.shop.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class OrderController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    // ================= CHECKOUT =================
    @GetMapping("/order/checkout")
    public String checkout(HttpSession session){

        Users user = (Users) session.getAttribute("user");

        if(user == null){
            return "redirect:/login";
        }

        List<Cart> carts = cartService.getCartByUser(user.getId());

        double total = 0;

        for(Cart c : carts){
            total += c.getQuantity() * c.getProduct().getPrice();
        }

        Orders order = new Orders();
        order.setUser(user);
        order.setTotalPrice(total);
        order.setOrderDate(LocalDateTime.now());

        orderService.createOrder(order);

        // xoá giỏ hàng sau khi đặt
        for(Cart c : carts){
            cartService.deleteCart(c.getId());
        }

        return "redirect:/orders";
    }

    // ================= ORDER HISTORY =================
    @GetMapping("/orders")
    public String orderHistory(HttpSession session, Model model){

        Users user = (Users) session.getAttribute("user");

        if(user == null){
            return "redirect:/login";
        }

        List<Orders> orders = orderService.getOrdersByUser(user.getId());

        model.addAttribute("orders",orders);

        return "orders";
    }

}