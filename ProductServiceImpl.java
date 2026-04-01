package com.example.shop.service.impl;

import com.example.shop.entity.Products;
import com.example.shop.repository.ProductsRepository;
import com.example.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductsRepository productsRepository;

    @Override
    public List<Products> getAllProducts() {
        return productsRepository.findAll();
    }

    @Override
    public Products getProductById(Integer id) {
        return productsRepository.findById(id).orElse(null);
    }

    @Override
    public List<Products> search(String keyword) {
        return productsRepository.findByNameContaining(keyword);
    }

    @Override
    public Products save(Products product) {
        return productsRepository.save(product);
    }

    @Override
    public void delete(Integer id) {
        productsRepository.deleteById(id);
    }
}
