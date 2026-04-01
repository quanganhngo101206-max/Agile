package com.example.shop.service;

import com.example.shop.entity.Orders;

import java.util.List;

public interface OrderService {

    Orders createOrder(Orders order);

    List<Orders> getOrdersByUser(Integer userId);

}
