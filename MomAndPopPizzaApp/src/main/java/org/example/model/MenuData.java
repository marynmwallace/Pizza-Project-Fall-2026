package org.example.model;

import java.util.List;
import org.example.model.MenuItem.Category;

public class MenuData {
    public static final List<MenuItem> ITEMS = List.of(
            new MenuItem("Pepperoni", "Classic pepperoni and mozzarella", 12.99, "pepperoni.png", Category.PIZZA),
            new MenuItem("Margherita", "Tomato, basil, fresh mozzarella", 11.99, "margherita.png", Category.PIZZA),
            new MenuItem("Veggie", "Peppers, onions, mushrooms, olives", 12.49, "veggie.png", Category.PIZZA),
            new MenuItem("Garlic Knots", "Six per order", 5.99, "knots.png", Category.SIDE),
            new MenuItem("Cola", "20 oz bottle", 2.49, "cola.png", Category.DRINK)
    );
}