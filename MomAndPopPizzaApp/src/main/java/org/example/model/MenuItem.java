package org.example.model;

public class MenuItem {
    public enum Category { PIZZA, SIDE, DRINK }

    private final String name, description, photoKey;
    private final double price;
    private final Category category;
    private final boolean featured;

    public MenuItem(String name, String description, double price,
                    String photoKey, Category category, boolean featured) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.photoKey = photoKey;
        this.category = category;
        this.featured = featured;
    }

    public MenuItem(String name, String description, double price,
                    String photoKey, Category category) {
        this(name, description, price, photoKey, category, false);
    }

    public String name() { return name; }
    public String description() { return description; }
    public double price() { return price; }
    public String photoKey() { return photoKey; }
    public Category category() { return category; }
    public boolean featured() { return featured; }

    public MenuItem forCart(String cartName, double cartPrice) {
        return new MenuItem(cartName, description, cartPrice, photoKey, category, false);
    }
}
