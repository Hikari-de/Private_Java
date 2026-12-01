package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    private final List<Order> orders = new ArrayList<>();
    private final Scanner sc;

    public OrderServiceImpl(Scanner sc) {
        this.sc = sc;
    }

    private Order findOrder(String id) {
        for (Order o : orders) {
            if (o.getId().equalsIgnoreCase(id)) {
                return o;
            }
        }
        throw new OrderNotFoundException(id);
    }

    private boolean existsOrder(String id) {
        for (Order o : orders) {
            if (o.getId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addOrder(Order order) {
        if (existsOrder(order.getId())) {
            throw new IllegalArgumentException("Order ID already exists.");
        }
        Product product = order.getProduct();
        if (order.getQuantity() > product.getStock()) {
            throw new IllegalArgumentException("Not enough stock. Available: " + product.getStock());
        }

        product.setStock(product.getStock() - order.getQuantity());
        orders.add(order);
    }

    @Override
    public void printOrders() {
        if (orders.isEmpty()) {
            System.out.println("\nNo orders yet.");
            return;
        }

        System.out.println("\n===== ORDER LIST =====");
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            System.out.println((i + 1) + ". Order ID: " + order.getId()
                    + " | Customer: " + order.getCustomer());
            System.out.println("   Product: " + order.getProduct());
            System.out.println("   Quantity: " + order.getQuantity()
                    + " | Total: " + order.getTotal());
        }
    }

    @Override
    public List<Order> getAll() {
        return new ArrayList<>(orders);
    }

    @Override
    public void updateOrder(String id) {
        Order order = findOrder(id);

        int quantity;
        while (true) {
            System.out.print("Enter new quantity: ");
            try {
                quantity = Integer.parseInt(sc.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0.");
        }

        Product product = order.getProduct();
        int available = product.getStock() + order.getQuantity();
        if (quantity > available) {
            throw new IllegalArgumentException("Not enough stock. Available: " + available);
        }

        product.setStock(available - quantity);
        order.setQuantity(quantity);
    }

    @Override
    public void deleteOrder(String id) {
        Order order = findOrder(id);
        Product product = order.getProduct();
        product.setStock(product.getStock() + order.getQuantity());
        orders.remove(order);
    }
}
