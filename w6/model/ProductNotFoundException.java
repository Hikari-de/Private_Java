package model;

public class ProductNotFoundException extends IllegalArgumentException {
    public ProductNotFoundException(String id) {
        super("Product not found: " + id);
    }
}
