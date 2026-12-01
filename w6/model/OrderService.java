package model;

import java.util.List;

public interface OrderService {
    void addOrder(Order order);

    void printOrders();

    List<Order> getAll();

    void updateOrder(String id);

    void deleteOrder(String id);
}
