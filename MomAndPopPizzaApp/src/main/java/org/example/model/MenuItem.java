package org.example.model;

import java.util.List;

// Stores the details and category of one menu item.

public class MenuItem {
    public enum Category { PIZZA, SIDE, DRINK }

    private final String name, description, photoKey, stockName;
    private final List<String> includedToppings;
    private final double price;
    private final Category category;
    private final boolean featured;

    public MenuItem(String name, String description, double price,
                    String photoKey, Category category, boolean featured) {
        this(name, description, price, photoKey, category, featured, List.of());
    }

    public MenuItem(String name, String description, double price,
                    String photoKey, Category category, boolean featured, List<String> includedToppings) {
        this(name, description, price, photoKey, category, featured, includedToppings, name);
    }

    private MenuItem(String name, String description, double price,
                     String photoKey, Category category, boolean featured,
                     List<String> includedToppings, String stockName) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.photoKey = photoKey;
        this.category = category;
        this.featured = featured;
        this.includedToppings = List.copyOf(includedToppings);
        this.stockName = stockName;
    }

    public MenuItem(String name, String description, double price,
                    String photoKey, Category category) {
        this(name, description, price, photoKey, category, false);
    }

    public String name() { return name; }
    public String stockName() { return stockName; }
    public String description() { return description; }
    public double price() { return price; }
    public String photoKey() { return photoKey; }
    public Category category() { return category; }
    public boolean featured() { return featured; }
    public List<String> includedToppings() { return includedToppings; }

    public MenuItem forCart(String cartName, double cartPrice) {
        return new MenuItem(cartName, description, cartPrice, photoKey, category, false,
                includedToppings, stockName);
    }
}
