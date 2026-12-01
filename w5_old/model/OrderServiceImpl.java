package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    private final List<Order> orders = new ArrayList<>();
    // Dùng chung Scanner với HitShop để không có 2 Scanner cùng đọc System.in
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
        return null;
    }

    @Override
    public void addOrder(Order order) {
        if (findOrder(order.getId()) != null) {
            System.out.println("Order ID already exists.");
            return;
        }
        Product product = order.getProduct();
        if (order.getQuantity() > product.getStock()) {
            System.out.println("Not enough stock. Available: " + product.getStock());
            return;
        }

        product.setStock(product.getStock() - order.getQuantity());   // trừ kho
        orders.add(order);
        System.out.println("Order added successfully!");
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
    public void updateOrder(String id) {
        Order order = findOrder(id);
        if (order == null) {
            System.out.println("Order not found.");
            return;
        }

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
            System.out.println("Quantity must be greater than 0.");
            return;
        }

        // Số hàng có thể đặt = kho hiện tại + số lượng đơn này đang giữ
        Product product = order.getProduct();
        int available = product.getStock() + order.getQuantity();
        if (quantity > available) {
            System.out.println("Not enough stock. Available: " + available);
            return;
        }

        product.setStock(available - quantity);
        order.setQuantity(quantity);
        System.out.println("Order updated successfully!");
    }

    @Override
    public void deleteOrder(String id) {
        Order order = findOrder(id);
        if (order == null) {
            System.out.println("Order not found.");
            return;
        }
        Product product = order.getProduct();
        product.setStock(product.getStock() + order.getQuantity());   // trả hàng về kho
        orders.remove(order);
        System.out.println("Order deleted successfully!");
    }
}
