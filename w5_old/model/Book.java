package model;

public abstract class Book extends Product {
    private String author;
    private int pageCount;
    private int publishYear;

    public Book(String id, String name, double price, int stock,
                String author, int pageCount, int publishYear) {
        super(id, name, price, stock);
        this.author = author;
        this.pageCount = pageCount;
        this.publishYear = publishYear;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }

    // Thể loại: lớp con cụ thể quyết định
    public abstract String getGenre();

    // Luật giá chung cho mọi loại sách
    @Override
    public boolean isExpensive() {
        return getPrice() > 20000;
    }

    @Override
    public String toString() {
        return super.toString() + " | author: " + author + " | genre: " + getGenre()
                + " | pages: " + pageCount + " | year: " + publishYear;
    }
}
