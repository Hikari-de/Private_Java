package model;

public class OrderNotFoundException extends IllegalArgumentException {
    public OrderNotFoundException(String id) {
        super("Order not found: " + id);
    }
}
