package service;

import models.Cart;

import java.util.ArrayList;
import java.util.List;

public interface CartService {
    String addProductToCart(Cart cart);
    void removeProductFromCart(List<Cart> cart, int id);
    int getTotalProductsInCart(Cart cart);
    double getCartTotal(Cart cart);
    List<Cart> viewCart(List<Cart> cart);
}
