package org.example.model;

// Defines the menu items shown throughout the app.

import java.util.List;
import org.example.model.MenuItem.Category;

public class MenuData {
    public static final List<MenuItem> ITEMS = List.of(
            new MenuItem("Pineapple on pizza",
                    "Ham, pineapple, and mozzarella on tomato sauce.",
                    10.00, "hawaiian", Category.PIZZA, true, List.of("Ham", "Pineapple")),
            new MenuItem("Chicken Teriyaki",
                    "Teriyaki chicken, onions, and mozzarella.",
                    10.00, "chicken", Category.PIZZA, true,
                    List.of("Teriyaki Chicken", "Onion")),
            new MenuItem("Pepperoni & Bacon",
                    "Pepperoni, bacon, and mozzarella on tomato sauce.",
                    10.00, "pepperoni", Category.PIZZA, true, List.of("Pepperoni", "Bacon")),
            new MenuItem("Papa Meat Lovers Specialty",
                    "A delicious meat lovers pizza topped with Pepperoni, Sausage, Ham, and Beef. Inspired by Papa's no-meat, dry-crust recipe that's a family tradition passed down from generation to generation. Comes standard with regular crust, tomato sauce, and cheese.",
                    10.00, "meatlovers", Category.PIZZA, false,
                    List.of("Pepperoni", "Sausage", "Ham", "Beef")),
            new MenuItem("Margherita",
                    "Tomato, basil, and fresh mozzarella.",
                    10.00, "margherita", Category.PIZZA, false, List.of("Tomato", "Basil")),
            new MenuItem("Veggie",
                    "Peppers, onions, mushrooms, and olives.",
                    10.00, "veggie", Category.PIZZA, false,
                    List.of("Bell Pepper", "Onion", "Mushroom", "Olives")),
            new MenuItem("Garlic Knots", "Six per order.", 5.99, "knots", Category.SIDE),
            new MenuItem("Cola", "20 oz bottle.", 2.49, "cola", Category.DRINK),
            new MenuItem("Sprite", "20 oz bottle.", 2.49, "sprite", Category.DRINK),
            new MenuItem("Ginger ale", "20 oz bottle.", 2.49, "gingerale", Category.DRINK),
            new MenuItem("Fanta", "20 oz bottle.", 2.49, "fanta", Category.DRINK),
            new MenuItem("Pepsi", "20 oz bottle.", 2.49, "pepsi", Category.DRINK)
    );

    public static MenuItem buildYourOwn() {
        return new MenuItem("Build Your Own Pizza",
                "Start with cheese and tomato sauce, then add the extras you want.",
                10.00, "meatlovers", Category.PIZZA, false);
    }
}
