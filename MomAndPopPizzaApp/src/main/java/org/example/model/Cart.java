package org.example.model;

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
    public static void clear() { lines.clear(); }

    public static int totalCount() {
        return lines.values().stream().mapToInt(Integer::intValue).sum();
    }

    public static double subtotal() {
        double sum = 0;
        for (Map.Entry<MenuItem, Integer> e : lines.entrySet()) sum += e.getKey().price() * e.getValue();
        return sum;
    }
}