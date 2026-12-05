package org.example.model;

// Stores cart quantities and calculates cart totals.

import org.example.model.databases.Databases;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private static final Map<MenuItem, Integer> lines = new LinkedHashMap<>();

    public static Map<MenuItem, Integer> lines() { return Collections.unmodifiableMap(lines); }
    public static int getQty(MenuItem item) {
        return lines.entrySet().stream()
                .filter(entry -> entry.getKey() == item
                        || entry.getKey().stockName().equals(item.stockName()))
                .mapToInt(Map.Entry::getValue)
                .sum();
    }

    public static boolean add(MenuItem item, int amount) {
        if (amount <= 0 || !hasStock(item, amount)) return false;
        changeStock(item, -amount);
        lines.merge(item, amount, Integer::sum);
        return true;
    }

    public static void decrement(MenuItem item) {
        int q = lines.getOrDefault(item, 0);
        if (q <= 0) return;
        changeStock(item, 1);
        if (q == 1) lines.remove(item); else lines.put(item, q - 1);
    }

    public static void decrementMatching(MenuItem item) {
        for (Map.Entry<MenuItem, Integer> entry : new ArrayList<>(lines.entrySet())) {
            if (!entry.getKey().stockName().equals(item.stockName())) continue;
            decrement(entry.getKey());
            return;
        }
    }

    public static void remove(MenuItem item) {
        int quantity = lines.getOrDefault(item, 0);
        if (quantity > 0) changeStock(item, quantity);
        lines.remove(item);
    }

    public static void removeMatching(MenuItem item) {
        for (Map.Entry<MenuItem, Integer> entry : new ArrayList<>(lines.entrySet())) {
            if (!entry.getKey().stockName().equals(item.stockName())) continue;
            remove(entry.getKey());
        }
    }

    public static void clearAndReturnToInventory() {
        lines.forEach((item, quantity) -> changeStock(item, quantity));
        lines.clear();
    }

    // Completed orders keep their inventory deductions, so this clear does not restock.
    public static void clear() { lines.clear(); }

    private static boolean hasStock(MenuItem item, int amount) {
        if (item.category() == MenuItem.Category.PIZZA) {
            for (String topping : toppingsIn(item)) {
                if (!Databases.checkInStock(topping, amount)) return false;
            }
            return true;
        }
        return Databases.checkInStock(item.stockName(), amount);
    }

    private static void changeStock(MenuItem item, int modifier) {
        if (item.category() == MenuItem.Category.PIZZA) {
            for (String topping : toppingsIn(item)) Databases.updateStock(topping, modifier);
        } else {
            Databases.updateStock(item.stockName(), modifier);
        }
    }

    private static String[] toppingsIn(MenuItem item) {
        String name = item.name();
        int marker = name.indexOf(" + ");
        if (marker < 0 || !name.endsWith(")")) return new String[0];
        String toppings = name.substring(marker + 3, name.length() - 1);
        return toppings.isBlank() ? new String[0] : toppings.split(",\\s*");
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
