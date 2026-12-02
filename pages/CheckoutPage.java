package pages;

import databases.Databases;
import elements.Customer;
import elements.Order;

import java.util.Scanner;

/**
 * The page for the checkout screen
 * @author Maryn Wallace
 */
public class CheckoutPage extends Page{
    private boolean delivery = false;
    private double time;
    private String paymentMethod;
    private static Order order;
    private Customer customer;

    public CheckoutPage() {

    }

    /**
     * Uses the phone number of the current customer to see if they are already in the customer database. If they are not,
     * a new record is created for the customer. Regardless, the customer's information will be used for the order.
     */
    public void fillCustomerInfo() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter customer phone number:");
        String phoneNumber = scanner.nextLine();
        if(Databases.getCustomers().containsKey(phoneNumber)) {
            customer = Databases.getCustomers().get(phoneNumber);
        }
        else {
            String name;
            String address;
            String closestLandmark;
            String accountType;

            System.out.println("Adding new customer.");
            System.out.println("Enter customer name:");
            name = scanner.nextLine();
            System.out.println("Enter customer address:");
            address = scanner.nextLine();
            System.out.println("Enter closest landmark to customer's address:");
            closestLandmark = scanner.nextLine();
            System.out.println("Enter account type:");
            accountType = scanner.nextLine();

            Customer newCustomer = new Customer(phoneNumber, name, address, closestLandmark, accountType);
            customer = newCustomer;
            Databases.addCustomer(customer);
        }

        if (order != null) {
            order.setCustomer(customer);
            order.setAddress(customer.getAddress());
        }
    }

    /**
     * Changes the current address if the order is for delivery.
     * @param address to change to.
     */
    public void setAddress(String address) {
        if(!delivery) {
            return;
        }
        else {
            if(customer != null) {
                order.setAddress(address);
            }
        }
    }

    /**
     * Sets whether the order is for delivery.
     * @param delivery status to be set to.
     */
    public void setDelivery(boolean delivery) {
        this.delivery = delivery;
        order.setDelivery(delivery);
    }

    /**
     * Processes the customers payment and creates the receipt, then clears the current order.
     */
    public void processPayment() {
        Scanner scanner = new Scanner(System.in);
        String paymentMethod;
        double amount;
        String cardNumber;

        order.calculateAndSetTotal();

        System.out.println("Enter payment method:");
        paymentMethod = scanner.nextLine();
        switch (paymentMethod) {
            case "credit_card": {
                order.setPaymentMethod("credit_card");
                System.out.println("Enter card number:");
                cardNumber = scanner.nextLine();
                order.createReceipt(cardNumber);
            }
            case "cash": {
                order.setPaymentMethod("cash");
                System.out.println("Enter payment amount:");
                amount = Double.parseDouble(scanner.nextLine());
                order.createReceipt(amount);
            }
            case "check": {
                order.setPaymentMethod("check");
                System.out.println("Enter payment amount:");
                amount = Double.parseDouble(scanner.nextLine());
                order.createReceipt(amount);
            }
        }

        clearOrder();
    }

    /**
     * Returns the checkout screen to its default state.
     */
    private void clearOrder() {
        delivery = false;
        time = 0;
        paymentMethod = null;
        order = null;
        customer = null;
    }

    /**
     * Gets the current order.
     * @return the order.
     */
    public static Order getOrder() {
        return order;
    }

    /**
     * Sets the order.
     * @param order to be set.
     */
    public static void setOrder(Order order) {
        CheckoutPage.order = order;
    }
}
