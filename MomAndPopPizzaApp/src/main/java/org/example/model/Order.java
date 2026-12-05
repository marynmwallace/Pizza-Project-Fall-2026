package org.example.model;

// Stores an order snapshot and calculates its totals.

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Order {
    public static class Line {
        public final String name;
        public final int qty;
        public final double amount;

        public Line(String name, int qty, double amount) {
            this.name = name;
            this.qty = qty;
            this.amount = amount;
        }
    }

    public final String id;
    public final String orderType;
    public final String address;
    public final String timeWindow;
    public final String paymentMethod;
    public final String placedAt;
    public final double subtotal;
    public final double deliveryFee;
    public final double tax;
    public final double total;
    public final List<Line> lines;

    public Order(String id, String orderType, String address, String timeWindow,
                 String paymentMethod, String placedAt, double subtotal,
                 double deliveryFee, double tax, double total, List<Line> lines) {
        this.id = id;
        this.orderType = orderType;
        this.address = address;
        this.timeWindow = timeWindow;
        this.paymentMethod = paymentMethod;
        this.placedAt = placedAt;
        this.subtotal = subtotal;
        this.deliveryFee = deliveryFee;
        this.tax = tax;
        this.total = total;
        this.lines = lines;
    }

    public static Order fromCart(String orderType, String address, String timeWindow,
                                 String paymentMethod, double deliveryFee, double taxRate) {
        List<Line> lines = new ArrayList<>();
        for (Map.Entry<MenuItem, Integer> e : Cart.lines().entrySet()) {
            lines.add(new Line(e.getKey().name(), e.getValue(), e.getKey().price() * e.getValue()));
        }
        double subtotal = Cart.subtotal();
        double fee = "Delivery".equals(orderType) ? deliveryFee : 0;
        double tax = (subtotal + fee) * taxRate;
        String id = "MP-" + (1000 + new Random().nextInt(9000));
        String placedAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM d, yyyy h:mm a"));
        return new Order(id, orderType, address, timeWindow, paymentMethod, placedAt,
                subtotal, fee, tax, subtotal + fee + tax, lines);
    }
}
