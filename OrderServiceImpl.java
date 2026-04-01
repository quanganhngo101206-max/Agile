package com.example.shop.service.impl;

import com.example.shop.entity.Orders;
import com.example.shop.repository.OrdersRepository;
import com.example.shop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrdersRepository ordersRepository;

    @Override
    public Orders createOrder(Orders order) {
        return ordersRepository.save(order);
    }

    @Override
    public List<Orders> getOrdersByUser(Integer userId) {
        return ordersRepository.findByUserId(userId);
    }
}
