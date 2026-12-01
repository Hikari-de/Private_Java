package model;

public class Horror extends Book {
    private int minAge; // độ tuổi tối thiểu được đọc

    public Horror(String id, String name, double price, int stock,
            String author, int pageCount, int publishYear, int minAge) {
        super(id, name, price, stock, author, pageCount, publishYear);
        this.minAge = minAge;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }

    @Override
    public String getGenre() {
        return "Horror";
    }

    @Override
    public String toString() {
        return super.toString() + " | min age: " + minAge;
    }
}
