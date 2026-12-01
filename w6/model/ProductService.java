package model;

public interface ProductService {
    void addProduct(Product product);

    Product findById(String id);

    boolean existsById(String id);

    void printProducts();
}
