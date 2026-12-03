package org.example.model;

import java.util.List;
import org.example.model.MenuItem.Category;

public class MenuData {
    public static final List<MenuItem> ITEMS = List.of(
            new MenuItem("Pineapple on pizza",
                    "Ham, pineapple, and mozzarella on tomato sauce.",
                    10.00, "hawaiian", Category.PIZZA, true),
            new MenuItem("Chicken Teriyaki",
                    "Teriyaki chicken, onions, and mozzarella.",
                    10.00, "chicken", Category.PIZZA, true),
            new MenuItem("Pepperoni & Bacon",
                    "Pepperoni, bacon, and mozzarella on tomato sauce.",
                    10.00, "pepperoni", Category.PIZZA, true),
            new MenuItem("Papa Meat Lovers Specialty",
                    "A delicious meat lovers pizza topped with Pepperoni, Sausage, Ham, and Beef. Inspired by Papa's no-meat, dry-crust recipe that's a family tradition passed down from generation to generation. Comes standard with regular crust, tomato sauce, and cheese.",
                    10.00, "meatlovers", Category.PIZZA, false),
            new MenuItem("Margherita",
                    "Tomato, basil, and fresh mozzarella.",
                    10.00, "margherita", Category.PIZZA, false),
            new MenuItem("Veggie",
                    "Peppers, onions, mushrooms, and olives.",
                    10.00, "veggie", Category.PIZZA, false),
            new MenuItem("Garlic Knots", "Six per order.", 5.99, "knots", Category.SIDE),
            new MenuItem("Cola", "20 oz bottle.", 2.49, "cola", Category.DRINK)
    );

    public static MenuItem buildYourOwn() {
        return new MenuItem("Build Your Own Pizza",
                "Start with cheese and tomato sauce, then add the extras you want.",
                10.00, "meatlovers", Category.PIZZA, false);
    }
}
