package model;

public class Romance extends Book {
    public Romance(String id, String name, double price, int stock,
            String author, int pageCount, int publishYear) {
        super(id, name, price, stock, author, pageCount, publishYear);
    }

    @Override
    public String getGenre() {
        return "Romance";
    }
}
