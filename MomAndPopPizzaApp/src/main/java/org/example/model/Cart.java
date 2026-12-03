package org.example.model;

import org.example.model.databases.Databases;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private static final Map<MenuItem, Integer> lines = new LinkedHashMap<>();

    public static Map<MenuItem, Integer> lines() { return Collections.unmodifiableMap(lines); }
    public static int getQty(MenuItem item) { return lines.getOrDefault(item, 0); }
    public static void add(MenuItem item, int n) { lines.merge(item, n, Integer::sum); }

    public static void decrement(MenuItem item) {
        int q = getQty(item);
        if (q <= 1) lines.remove(item); else lines.put(item, q - 1);
    }

    public static void remove(MenuItem item) { lines.remove(item); }

    /**
     * First iterates through lines to put each MenuItem (Or each topping on a pizza) being removed from the cart back
     * into the inventory, then clears lines.
     */
    public static void clearAndReturnToInventory() {
        for (MenuItem item : lines.keySet()) {
            if (item.category() == MenuItem.Category.PIZZA) {
                for(int i = 1; i <= lines.get(item); i++) {
                    String[] splitOffToppings = item.name().split(" -- ");
                    String[] toppings = splitOffToppings[1].split(", ");
                    toppings[toppings.length - 1] = toppings[toppings.length - 1].substring(0, toppings[toppings.length - 1].length() - 1); //Removes the ")" on the end
                    for(String s : toppings) {
                        Databases.updateStock(s, 1);
                    }
                }
            }
            else if (item.category() == MenuItem.Category.SIDE || item.category() == MenuItem.Category.DRINK) {
                Databases.updateStock(item.name(), lines.get(item));
            }
        }
        lines.clear();
    }

    public static void clear() {
        lines.clear();
    }

    public static int totalCount() {
        return lines.values().stream().mapToInt(Integer::intValue).sum();
    }

    public static double subtotal() {
        double sum = 0;
        for (Map.Entry<MenuItem, Integer> e : lines.entrySet()) sum += e.getKey().price() * e.getValue();
        return sum;
    }
}