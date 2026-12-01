package model;

import java.time.LocalDate;

public class Rose extends Flower {
    public Rose(String id, String name, double price, int stock, String origin, String colour, LocalDate expiryDate) {
        super(id, name, price, stock, origin, colour, expiryDate);
    }

    @Override
    public boolean isExpensive() {
        return getPrice() > 100000;
    }
}
