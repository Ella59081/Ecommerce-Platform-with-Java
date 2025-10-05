package service.impl;
import models.Cart;
import service.CartService;
import java.util.List;

public class CartServiceImpl implements CartService {
    @Override
    public String addProductToCart(Cart cart) {
        cart.cartCatalog.add(cart);
        cart.setId(cart.cartCatalog.getLast().getId() + 1);
        return "Product successfully added";
    }

    @Override
    public void removeProductFromCart(List<Cart> cart, int id) {
        boolean productExists = false;
        for(int i = 0; i < cart.size(); i++){
            if(id == cart.get(i).getId()){
                cart.remove(cart.get(i));
                productExists = true;
                System.out.println("Product successfully removed");
            }
        }
        if(!productExists){
            System.out.println("Product not found");
        }
    }

    @Override
    public int getTotalProductsInCart(Cart cart) {
        int cartCount = 0;
        for(Cart ct : cart.cartCatalog){
            cartCount++;
        }
        return cartCount;
    }

    @Override
    public double getCartTotal(Cart cart) {
        double total = 0;
        for(Cart ct: cart.cartCatalog){
            total += ct.getPrice();
        }
        return total;
    }

    @Override
    public List<Cart> viewCart(List<Cart> cart) {
        if(cart.isEmpty()){
            System.out.println("You have no items in your cart");
        }
        return cart;
    }

}
