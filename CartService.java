package com.example.shop.service;

import com.example.shop.entity.Cart;

import java.util.List;

public interface CartService {

    List<Cart> getCartByUser(Integer userId);

    Cart addToCart(Cart cart);

    void deleteCart(Integer id);

}