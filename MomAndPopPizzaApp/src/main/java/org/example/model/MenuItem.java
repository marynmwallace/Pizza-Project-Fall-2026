package org.example.model;

import org.example.model.databases.Databases;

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

    /**
     * Checks if the inventory has at least the given amount of the menu item.
     * @param amount the amount to check.
     * @return whether the inventory has the given amount of the menu item.
     */
    public boolean checkInStock(int amount) {
        return Databases.checkInStock(this.name, amount);
    }

    /**
     * Updates the inventory with the given modifier.
     * @param modifier to add to the inventory. This parameter may be positive or negative.
     */
    public void updateStock(int modifier) {
        Databases.updateStock(this.name, modifier);
    }
}
