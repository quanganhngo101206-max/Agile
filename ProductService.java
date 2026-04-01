package com.example.shop.service;

import com.example.shop.entity.Products;

import java.util.List;

public interface ProductService {

    List<Products> getAllProducts();

    Products getProductById(Integer id);

    List<Products> search(String keyword);

    Products save(Products product);

    void delete(Integer id);

}
