package service;

import models.Cart;
import models.Products;

import java.util.List;

public interface ProductService {
    List<Products> viewAllProducts(List<Products> products);
    String addProduct(Products products);
    void removeProduct(List<Products> products, int id);
    int getTotalProducts(List<Products> products);
    void UpdateProduct(List<Products> products, int id);
}
