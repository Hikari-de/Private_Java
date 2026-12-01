package model;

import java.time.LocalDate;

public class Heliotrope extends Flower {
    public Heliotrope(String id, String name, double price, int stock, String origin, String colour, LocalDate expiryDate) {
        super(id, name, price, stock, origin, colour, expiryDate);
    }

    @Override
    public boolean isExpensive() {
        return getPrice() > 50000;
    }
}
