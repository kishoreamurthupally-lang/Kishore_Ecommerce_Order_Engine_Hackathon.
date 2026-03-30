package services;

import java.util.*;

import model.*;

public class CartService {

    private Map<String, Cart> userCarts = new HashMap<>();

    public Cart getCart(String user) {

        if (!userCarts.containsKey(user)) {
            userCarts.put(user, new Cart());
        }

        return userCarts.get(user);
    }

    public void addToCart(String user, Product product, int qty) {

        if (product == null) {
            System.out.println("Product not found");
            return;
        }

        if (qty <= 0) {
            System.out.println("Invalid quantity");
            return;
        }

        if (product.getStock() < qty) {
            System.out.println("Not enough stock");
            return;
        }

        product.reduceStock(qty);
        getCart(user).addItem(product, qty);

        System.out.println("Item added");
    }

    public void removeFromCart(String user, int productId) {

        Cart cart = getCart(user);
        boolean found = false;

        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getId() == productId) {
                item.getProduct().increaseStock(item.getQuantity());
                found = true;
                break;
            }
        }

        if (found) {
            cart.removeItem(productId);
            System.out.println("Item removed");
        } else {
            System.out.println("Item not found");
        }
    }

    public void viewCart(String user) {

        Cart cart = getCart(user);

        if (cart.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }

        for (CartItem item : cart.getItems()) {
            System.out.println(item.getProduct().getName() + " x " + item.getQuantity());
        }

        System.out.println("Total: " + cart.getTotal());
    }

    
    public void clearCart(String user) {

        Cart cart = getCart(user);

        if (cart.isEmpty()) {
            return;
        }

        cart.getItems().clear();
    }
}