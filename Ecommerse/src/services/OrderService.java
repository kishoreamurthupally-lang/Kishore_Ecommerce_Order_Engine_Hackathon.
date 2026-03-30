package services;

import java.util.*;

import model.*;

public class OrderService {

    private List<Order> orders = new ArrayList<>();
    private int counter = 1;

    public Order placeOrder(Cart cart, PaymentService paymentService) {

        if (cart.isEmpty()) {
            System.out.println("Cart is empty");
            return null;
        }

        double total = cart.getTotal();
        List<CartItem> items = new ArrayList<>(cart.getItems());

        Order order = new Order(counter++, items, total);

        boolean success = paymentService.processPayment();

        if (!success) {
            System.out.println("Payment failed");

            for (CartItem item : items) {
                item.getProduct().increaseStock(item.getQuantity());
            }

            order.setStatus("FAILED");
            orders.add(order);
            return order;
        }

        order.setStatus("PAID");
        orders.add(order);

        System.out.println("Order placed");
        return order;
    }

    public void viewOrders() {

        if (orders.isEmpty()) {
            System.out.println("No orders");
            return;
        }

        for (Order o : orders) {
            System.out.println(o);
        }
    }
    
 // add this inside OrderService

    public void cancelOrder(int orderId) {

        for (Order o : orders) {
            if (o.getOrderId() == orderId) {

                if (o.getStatus().equals("CANCELLED")) {
                    System.out.println("Already cancelled");
                    return;
                }

                o.setStatus("CANCELLED");
                System.out.println("Order cancelled");
                return;
            }
        }

        System.out.println("Order not found");
    }
}