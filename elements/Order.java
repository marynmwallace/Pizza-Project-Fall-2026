package elements;

import databases.Databases;
import pages.AccountInfoPage;

import java.text.NumberFormat;
import java.util.ArrayList;

/**
 * The customer's current order.
 * @author Maryn Wallace
 */
public class Order {
    private int id;
    private Customer customer;
    private Employee employee;
    private ArrayList<Pizza> pizzas = new ArrayList<>();
    private ArrayList<MenuItem> sides = new ArrayList<>();
    private ArrayList<MenuItem> drinks = new ArrayList<>();
    private String address;
    private final double TAX_1 = 0.05;
    private final double TAX_2 = 0.08;
    private final double[] TAXES = {TAX_1, TAX_2};
    private final double PROCESSING_FEE = 0.10;
    private boolean delivery = false;
    private final double DELIVERY_FEE = 3.50;
    private double total;
    private String paymentMethod = "credit_card";

    public Order() {
        this.employee = Databases.getEmployees().get(AccountInfoPage.getId());
        id = (int) Math.round(Math.random() * 1000000); //6-digit number
    }

    /**
     * Checks whether the order contains at least one of the given item.
     * @param item to be checked.
     * @return if the order contains at least one of the item.
     */
    public boolean contains(MenuItem item) {
        switch(item.getItemType()) {
            case "pizza": return pizzas.contains((Pizza) item);
            case "side": return sides.contains(item);
            case "drink": return drinks.contains(item);
            default: return false;
        }
    }

    /**
     * Adds the given item to the order.
     * @param item to be added.
     */
    public void addItem(MenuItem item) {
        switch(item.getItemType()) {
            case "pizza" -> pizzas.add((Pizza) item);
            case "side" -> sides.add(item);
            case "drink" -> drinks.add(item);
            default -> {
                break;
            }
        }
    }

    /**
     * Removes the given item from the order.
     * @param item to be removed.
     */
    public void removeItem(MenuItem item) {
        switch(item.getItemType()) {
            case "pizza" -> pizzas.remove((Pizza) item);
            case "side" -> sides.remove(item);
            case "drink" -> drinks.remove(item);
            default -> {
                break;
            }
        }
    }

    /**
     * Checks if the order is for delivery and, if so, applies the delivery fee.
     * @return the delivery fee, if any.
     */
    public double getDeliveryFee() {
        if(delivery) {
            return DELIVERY_FEE;
        }
        else return 0.00;
    }

    /**
     * Calculates the total based on the total of item prices, taxes, and fees. It then sets total to that amount.
     */
    public void calculateAndSetTotal() {
        double total = 0;

        for(Pizza item : pizzas) {
            total += item.getPrice();
        }
        for(MenuItem item : sides) {
            total += item.getPrice();
        }
        for(MenuItem item : drinks) {
            total += item.getPrice();
        }

        double taxes = 0;
        for(double d : TAXES) {
            taxes += total * d;
        }
        total += taxes;

        total += getDeliveryFee();
        total += PROCESSING_FEE;

        this.total = total;
    }

    /**
     * Creates the receipt with the given amount paid by the customer and their card number.
     * @param amountPaid by the customer, may be greater than the total.
     * @param cardNumber of the customer, if applicable.
     * @return the receipt as a concatenated string.
     */
    public String createReceipt(Double amountPaid, String cardNumber) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance();
        int itemCount = 1;
        double subtotal = 0.00;
        double change = amountPaid - total;

        String receipt = customer.getName() + "\n";
        receipt += "\n\n";

        for(Pizza item : pizzas) {
            receipt += "Item " + itemCount + "     " + item.getName() + "     $" + formatter.format(item.getPrice()) + "\n";
            subtotal += item.getPrice();
            itemCount++;
        }
        for(MenuItem item : drinks) {
            receipt += "Item " + itemCount + "     " + item.getName() + "     $" + formatter.format(item.getPrice()) + "\n";
            subtotal += item.getPrice();
            itemCount++;
        }
        for(MenuItem item : sides) {
            receipt += "Item " + itemCount + "     " + item.getName() + "     $" + formatter.format(item.getPrice()) + "\n";
            subtotal += item.getPrice();
            itemCount++;
        }

        receipt += "\nSubtotal     $" + formatter.format(subtotal) + "\n";
        for(int i = 0; i < TAXES.length; i++) {
            receipt += "Tax " + (i + 1) + "     " + TAXES[i] + "%     $" + formatter.format(subtotal * TAXES[i]) + "\n";
        }
        receipt += "Processing Fee     $" + formatter.format(PROCESSING_FEE) + "\n";
        receipt += "Delivery Fee     $" + formatter.format(getDeliveryFee()) + "\n";
        receipt += "Total     $" + formatter.format(total) + "\n\n";

        switch (paymentMethod) {
            case "credit_card" -> receipt += "Credit Tend     $" + formatter.format(total) + "\n";
            case "cash" -> receipt += "Cash     $" + formatter.format(amountPaid) + "\n";
            case "check" -> receipt += "Check     $" + formatter.format(amountPaid) + "\n";
        }
        receipt += "Change Due     $" + formatter.format(change) + "\n";

        if (paymentMethod.equals("credit_card")) {
            receipt += "Card Information     **** **** **** " + cardNumber.substring(11) + "\n";
        }
        receipt += "Order ID     " + id + "\n";
        receipt += "Employee     " + employee.getName() + "\n\n";

        receipt += "Items sold: " + (itemCount - 1);

        return receipt;
    }

    /**
     * Creates a receipt using the amount paid but no credit card number.
     * @param amount paid by the customer.
     * @return the receipt as a concatenated string.
     */
    public String createReceipt(double amount) {
        return createReceipt(amount, "null");
    }

    /**
     * Creates the receipt using the credit card number of the customer, the amount paid is assumed equal to the total.
     * @param cardNumber of the customer;
     * @return the receipt as a concatenated string.
     */
    public String createReceipt(String cardNumber) {
        return createReceipt(total, cardNumber);
    }

    /**
     * Sets the customer who is making the order.
     * @param customer to be set to.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Sets the address to be delivered to.
     * @param address to be set to.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Sets whether the order is for delivery.
     * @param delivery status to be set to.
     */
    public void setDelivery(boolean delivery) {
        this.delivery = delivery;
    }

    /**
     * Sets the payment method of the customer.
     * @param paymentMethod to be set to.
     */
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
