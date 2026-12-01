package model;

import java.time.LocalDate;

public abstract class Drink extends Product implements Perishable {
    private int volumeMl;
    private LocalDate expiryDate;

    public Drink(String id, String name, double price, int stock, int volumeMl, LocalDate expiryDate) {
        super(id, name, price, stock);
        this.volumeMl = volumeMl;
        this.expiryDate = expiryDate;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public void setVolumeMl(int volumeMl) {
        this.volumeMl = volumeMl;
    }

    @Override
    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public abstract boolean isSugarFree();

    @Override
    public boolean isExpensive() {
        return getPrice() > 30000;
    }

    @Override
    public String toString() {
        return super.toString() + " | volume: " + volumeMl + "ml | sugar-free: " + isSugarFree();
    }
}
