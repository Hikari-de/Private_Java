package model;

public class SciFi extends Book {
    private String setting; // bối cảnh: không gian, tương lai, hậu tận thế...

    public SciFi(String id, String name, double price, int stock,
            String author, int pageCount, int publishYear, String setting) {
        super(id, name, price, stock, author, pageCount, publishYear);
        this.setting = setting;
    }

    public String getSetting() {
        return setting;
    }

    public void setSetting(String setting) {
        this.setting = setting;
    }

    @Override
    public String getGenre() {
        return "Sci-Fi";
    }

    @Override
    public String toString() {
        return super.toString() + " | setting: " + setting;
    }
}
