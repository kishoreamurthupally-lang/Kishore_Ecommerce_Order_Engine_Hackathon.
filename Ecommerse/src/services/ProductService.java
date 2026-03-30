package services;

import java.util.*;
import model.Product;

public class ProductService {

    private Map<Integer, Product> products = new HashMap<>();

    public void addProduct(Product product) {

        if (product == null) {
            System.out.println("Invalid product");
            return;
        }

        if (products.containsKey(product.getId())) {
            System.out.println("Product id already exists");
            return;
        }

        if (product.getStock() < 0 || product.getPrice() < 0) {
            System.out.println("Invalid values");
            return;
        }

        products.put(product.getId(), product);
        System.out.println("Product added");
    }

    public Product getProduct(int id) {

        Product p = products.get(id);

        if (p == null) {
            System.out.println("Product not found");
        }

        return p;
    }

    public void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("No products");
            return;
        }

        for (Product p : products.values()) {
            System.out.println(p);
        }
    }

    public void lowStockAlert() {

        boolean found = false;

        for (Product p : products.values()) {
            if (p.getStock() <= 5) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low stock products");
        }
    }
}