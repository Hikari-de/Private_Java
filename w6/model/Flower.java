package model;

import java.time.LocalDate;

public abstract class Flower extends Product implements Perishable {
    private String origin;
    private String colour;
    private LocalDate expiryDate;

    public Flower(String id, String name, double price, int stock, String origin, String colour, LocalDate expiryDate) {
        super(id, name, price, stock);
        this.origin = origin;
        this.colour = colour;
        this.expiryDate = expiryDate;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    @Override
    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    @Override
    public String toString() {
        return super.toString() + " | origin: " + origin + " | colour: " + colour;
    }
}
