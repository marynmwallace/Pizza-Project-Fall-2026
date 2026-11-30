package org.example.model;

public class MenuItem {
    public enum Category { PIZZA, SIDE, DRINK }

    private final String name, description, imageFile;
    private final double price;
    private final Category category;

    public MenuItem(String name, String description, double price,
                    String imageFile, Category category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageFile = imageFile;
        this.category = category;
    }

    public String name() { return name; }
    public String description() { return description; }
    public double price() { return price; }
    public String imageFile() { return imageFile; }
    public Category category() { return category; }
}