package model;

import java.time.LocalDate;

public class Tea extends Drink {
    private String flavor;
    private boolean sugarFree;

    public Tea(String id, String name, double price, int stock, int volumeMl, String flavor, boolean sugarFree, LocalDate expiryDate) {
        super(id, name, price, stock, volumeMl, expiryDate);
        this.flavor = flavor;
        this.sugarFree = sugarFree;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    @Override
    public boolean isSugarFree() {
        return sugarFree;
    }

    // Trà đắt hơn mức chung của đồ uống
    @Override
    public boolean isExpensive() {
        return getPrice() > 40000;
    }

    @Override
    public String toString() {
        return super.toString() + " | flavor: " + flavor;
    }
}
