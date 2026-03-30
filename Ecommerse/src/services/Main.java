package services;

import java.util.Scanner;

import model.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductService productService = new ProductService();
        CartService cartService = new CartService();
        OrderService orderService = new OrderService();
        PaymentService paymentService = new PaymentService();
        LogService logService = new LogService();

        String user = "user1";
        double discount = 0;

        while (true) {

            System.out.println("\n1 Add Product");
            System.out.println("2 View Products");
            System.out.println("3 Add to Cart");
            System.out.println("4 Remove from Cart");
            System.out.println("5 View Cart");
            System.out.println("6 Apply Coupon");
            System.out.println("7 Place Order");
            System.out.println("8 View Orders");
            System.out.println("9 Low Stock Alert");
            System.out.println("10 Cancel Order");
            System.out.println("11 Return Product");
            System.out.println("12 Simulate Concurrent Users");
            System.out.println("13 View Logs");
            System.out.println("0 Exit");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input");
                sc.next();
                continue;
            }

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Id: ");
                        int id = sc.nextInt();

                        System.out.print("Name: ");
                        String name = sc.next();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Stock: ");
                        int stock = sc.nextInt();

                        productService.addProduct(new Product(id, name, price, stock));
                        logService.addLog("Product added: " + name);

                    } catch (Exception e) {
                        System.out.println("Invalid input while adding product");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    productService.viewProducts();
                    break;

                case 3:
                    try {
                        System.out.print("Product id: ");
                        int pid = sc.nextInt();

                        Product p = productService.getProduct(pid);

                        if (p != null) {
                            System.out.print("Qty: ");
                            int qty = sc.nextInt();
                            cartService.addToCart(user, p, qty);
                            logService.addLog("Added to cart: " + p.getName());
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input");
                        sc.nextLine();
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Product id: ");
                        int removeId = sc.nextInt();
                        cartService.removeFromCart(user, removeId);
                        logService.addLog("Removed item id: " + removeId);
                    } catch (Exception e) {
                        System.out.println("Invalid input");
                        sc.nextLine();
                    }
                    break;

                case 5:
                    cartService.viewCart(user);
                    break;

                case 6:
                    System.out.print("Enter coupon: ");
                    String code = sc.next();

                    if (code.equals("SAVE10")) {
                        discount = 10;
                        System.out.println("10 percent discount applied");
                    } else if (code.equals("FLAT200")) {
                        discount = 200;
                        System.out.println("200 discount applied");
                    } else {
                        System.out.println("Invalid coupon");
                    }
                    break;

                case 7:
                    Cart cart = cartService.getCart(user);

                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty");
                        break;
                    }

                    double total = cart.getTotal();

                    if (discount == 10) {
                        total = total - (total * 0.1);
                    } else if (discount == 200) {
                        total = total - 200;
                    }

                    System.out.println("Final amount: " + total);

                    Order order = orderService.placeOrder(cart, paymentService);

                    if (order != null) {
                        cartService.clearCart(user);
                        discount = 0;
                        logService.addLog("Order placed id: " + order.getOrderId());
                    }

                    break;

                case 8:
                    orderService.viewOrders();
                    break;

                case 9:
                    productService.lowStockAlert();
                    break;

                case 10:
                    try {
                        System.out.print("Enter order id: ");
                        int oid = sc.nextInt();
                        orderService.cancelOrder(oid);
                        logService.addLog("Order cancelled id: " + oid);
                    } catch (Exception e) {
                        System.out.println("Invalid input");
                        sc.nextLine();
                    }
                    break;

                case 11:
                    try {
                        System.out.print("Enter product id: ");
                        int pid = sc.nextInt();

                        Product rp = productService.getProduct(pid);
                        if (rp != null) {
                            rp.increaseStock(1);
                            System.out.println("Product returned");
                            logService.addLog("Product returned id: " + pid);
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input");
                        sc.nextLine();
                    }
                    break;

                case 12:

                    Thread t1 = new Thread(() -> {
                        Product p1 = productService.getProduct(1);
                        if (p1 != null) {
                            cartService.addToCart("user1", p1, 2);
                        }
                    });

                    Thread t2 = new Thread(() -> {
                        Product p2 = productService.getProduct(1);
                        if (p2 != null) {
                            cartService.addToCart("user2", p2, 2);
                        }
                    });

                    t1.start();
                    t2.start();

                    logService.addLog("Concurrent users simulated");
                    break;

                case 13:
                    logService.showLogs();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}