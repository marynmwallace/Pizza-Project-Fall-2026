package org.example.cart;

// Manages pickup or delivery, payment, and order placement.

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.App;
import org.example.model.Cart;
import org.example.model.Customer;
import org.example.model.MenuItem;
import org.example.model.Order;
import org.example.model.Session;
import org.example.model.databases.Databases;

public class CheckoutController {
    private static final double TAX_RATE = 0.08;
    private static final double DELIVERY_FEE = 3.99;

    @FXML private RadioButton deliveryRadio, pickupRadio, applePayRadio, googlePayRadio, cardRadio, cashRadio;
    @FXML private VBox addressBox, deliveryAddressInputBox, cardBox, summaryBox, newCustomerBox;
    @FXML private StackPane deliveryMap;
    @FXML private TextField addressField, customerPhoneField, customerNameField, customerAddressField, landmarkField,
            customerAccountTypeField, cardNumberField, expiryField;
    @FXML private PasswordField cvvField;
    @FXML private Label errorLabel, timeLabel, cashHintLabel, customerLookupLabel, addressLabel;
    @FXML private ComboBox<String> timeSlotBox;
    @FXML private Button confirmButton, newCustomerButton, saveCustomerButton;
    private boolean customerNeedsDetails;
    private boolean enteringNewCustomer;

    @FXML
    public void initialize() {
        newCustomerButton.setOnAction(event -> startNewCustomerEntry());
        saveCustomerButton.setOnAction(event -> saveNewCustomer());
        addressField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!customerAddressField.getText().equals(newValue)) customerAddressField.setText(newValue);
            updateDeliveryMap();
        });
        customerAddressField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!addressField.getText().equals(newValue)) addressField.setText(newValue);
        });
        customerPhoneField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (enteringNewCustomer) return;
            customerNeedsDetails = false;
            show(newCustomerBox, false);
            customerLookupLabel.setText("");
            customerNameField.clear();
            customerAddressField.clear();
            landmarkField.clear();
            customerAccountTypeField.clear();
            addressField.clear();
            updateAddressVisibility();
        });
        updateOrderType();
        updatePayment();
    }

    @FXML
    private void updateOrderType() {
        updateAddressVisibility();
        updateDeliveryMap();
        timeLabel.setText(deliveryRadio.isSelected() ? "Delivery window" : "Pickup window");
        fillTimeWindows();
        updateSummary();
    }

    @FXML
    private void lookupCustomer() {
        enteringNewCustomer = false;
        String phone = Databases.normalizePhone(customerPhoneField.getText());
        if (phone.length() != 10) {
            customerLookupLabel.setText("Enter a valid 10-digit phone number.");
            customerNeedsDetails = false;
            show(newCustomerBox, false);
            updateAddressVisibility();
            return;
        }

        Customer customer = Databases.findCustomerByPhone(phone);
        if (customer == null) {
            customerNeedsDetails = true;
            customerLookupLabel.setText("No account found. Enter the customer's details to add an account.");
            show(newCustomerBox, true);
            addressField.clear();
            customerAddressField.clear();
            updateAddressVisibility();
            return;
        }

        customerNeedsDetails = false;
        show(newCustomerBox, false);
        addressField.setText(customer.getAddress());
        customerNameField.setText(customer.getName());
        customerAddressField.setText(customer.getAddress());
        landmarkField.setText(customer.getClosestLandmark());
        customerAccountTypeField.setText(customer.getAccountType());
        customerLookupLabel.setText("Name: " + customer.getName()
                + "\nAddress: " + customer.getAddress()
                + "\nNearest landmark: " + customer.getClosestLandmark());
        updateAddressVisibility();
    }

    @FXML
    private void startNewCustomerEntry() {
        if (newCustomerBox.isVisible()) {
            show(newCustomerBox, false);
            customerLookupLabel.setText("Customer details hidden. Select Add New Customer to reopen them.");
            return;
        }
        boolean alreadyEnteringDetails = customerNeedsDetails;
        enteringNewCustomer = true;
        customerNeedsDetails = true;
        if (!alreadyEnteringDetails) {
            customerNameField.clear();
            customerAddressField.clear();
            landmarkField.clear();
            customerAccountTypeField.clear();
            addressField.clear();
        }
        customerLookupLabel.setText("Enter the new customer's phone number and details below.");
        show(newCustomerBox, true);
        updateAddressVisibility();
    }

    private void saveNewCustomer() {
        String phone = Databases.normalizePhone(customerPhoneField.getText());
        if (phone.length() != 10) {
            customerLookupLabel.setText("Enter a valid 10-digit phone number above before saving.");
            return;
        }
        if (customerNameField.getText().isBlank() || customerAddressField.getText().isBlank()
                || landmarkField.getText().isBlank() || customerAccountTypeField.getText().isBlank()) {
            customerLookupLabel.setText("Fill in the name, address, nearest landmark, and account type before saving.");
            return;
        }

        Customer customer = new Customer(phone, customerNameField.getText().trim(),
                customerAddressField.getText().trim(), landmarkField.getText().trim(),
                customerAccountTypeField.getText().trim());
        if (!Databases.createCustomer(customer)) {
            customerLookupLabel.setText("That phone number already has an account. Check the number again.");
            return;
        }

        addressField.setText(customer.getAddress());
        customerNeedsDetails = false;
        enteringNewCustomer = false;
        show(newCustomerBox, false);
        customerLookupLabel.setText("Customer saved: " + customer.getName()
                + "\nAddress: " + customer.getAddress()
                + "\nNearest landmark: " + customer.getClosestLandmark());
        updateAddressVisibility();
    }

    @FXML
    private void updatePayment() {
        show(cardBox, cardRadio.isSelected());
        show(cashHintLabel, cashRadio.isSelected());
        if (confirmButton != null) {
            confirmButton.setText(cashRadio.isSelected() ? "Continue to Cash Confirmation" : "Confirm Order");
        }
    }

    private void fillTimeWindows() {
        // Keep the current choice when possible and refresh options for the selected order type.
        String previous = timeSlotBox.getValue();
        timeSlotBox.getItems().clear();
        boolean delivery = deliveryRadio.isSelected();
        timeSlotBox.getItems().add(delivery ? "ASAP (25–35 min)" : "ASAP (15–20 min)");

        LocalTime start = LocalTime.now().plusMinutes(delivery ? 45 : 20);
        int minute = start.getMinute();
        start = start.withMinute(minute < 30 ? 30 : 0);
        if (minute >= 30) start = start.plusHours(1);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("h:mm a");
        for (int i = 0; i < 8; i++) {
            LocalTime slotStart = start.plusMinutes(i * 30L);
            LocalTime slotEnd = slotStart.plusMinutes(30);
            timeSlotBox.getItems().add(slotStart.format(fmt) + " – " + slotEnd.format(fmt));
        }
        if (previous != null && timeSlotBox.getItems().contains(previous)) {
            timeSlotBox.setValue(previous);
        } else {
            timeSlotBox.getSelectionModel().selectFirst();
        }
    }

    private void updateSummary() {
        // Rebuild totals whenever cart contents or delivery choice changes.
        summaryBox.getChildren().clear();
        for (Map.Entry<MenuItem, Integer> e : Cart.lines().entrySet()) {
            summaryBox.getChildren().add(line(e.getKey().name() + " x" + e.getValue(),
                    String.format("$%.2f", e.getKey().price() * e.getValue()), false));
        }
        double sub = Cart.subtotal();
        double fee = deliveryRadio.isSelected() ? DELIVERY_FEE : 0;
        double tax = (sub + fee) * TAX_RATE;

        summaryBox.getChildren().add(new Separator());
        summaryBox.getChildren().add(line("Subtotal", String.format("$%.2f", sub), false));
        if (fee > 0) summaryBox.getChildren().add(line("Delivery fee", String.format("$%.2f", fee), false));
        summaryBox.getChildren().add(line(String.format("Tax (%.1f%%)", TAX_RATE * 100),
                String.format("$%.2f", tax), false));
        summaryBox.getChildren().add(new Separator());
        summaryBox.getChildren().add(line("Total", String.format("$%.2f", sub + fee + tax), true));
    }

    private HBox line(String left, String right, boolean bold) {
        Label l = new Label(left);
        Label r = new Label(right);
        String style = "-fx-text-fill: black;" + (bold ? " -fx-font-weight: bold;" : "");
        l.setStyle(style);
        r.setStyle(style);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return new HBox(l, spacer, r);
    }

    @FXML
    private void placeOrder() throws IOException {
        if (Cart.totalCount() == 0) {
            errorLabel.setText("Your cart is empty.");
            return;
        }
        if (deliveryRadio.isSelected() && !isValidDeliveryAddress(addressField.getText())) {
            errorLabel.setText("Enter a street address, city, and 5-digit ZIP code.");
            return;
        }
        if (customerNeedsDetails && (customerNameField.getText().isBlank()
                || addressField.getText().isBlank()
                || landmarkField.getText().isBlank()
                || customerAccountTypeField.getText().isBlank())) {
            errorLabel.setText("For a new customer, enter their name, address, nearest landmark, and account type.");
            return;
        }
        if (customerNeedsDetails && Databases.normalizePhone(customerPhoneField.getText()).length() != 10) {
            errorLabel.setText("Enter a valid 10-digit customer phone number.");
            return;
        }
        if (customerNeedsDetails) {
            errorLabel.setText("Save the new customer details before confirming the order.");
            return;
        }
        if (timeSlotBox.getValue() == null || timeSlotBox.getValue().isBlank()) {
            errorLabel.setText("Select a time window.");
            return;
        }
        if (cardRadio.isSelected() && (cardNumberField.getText().isBlank()
                || expiryField.getText().isBlank() || cvvField.getText().isBlank())) {
            errorLabel.setText("Enter your card details.");
            return;
        }

        Session.draftOrder = Order.fromCart(
                deliveryRadio.isSelected() ? "Delivery" : "Pickup",
                deliveryRadio.isSelected() ? addressField.getText().trim() : "Pickup in store",
                timeSlotBox.getValue(),
                paymentMethodName(),
                DELIVERY_FEE,
                TAX_RATE);

        if (cashRadio.isSelected()) {
            App.setRoot("cart/cashConfirm");
            return;
        }

        Session.commitDraftOrder();
        App.setRoot("cart/confirmation");
    }

    private String paymentMethodName() {
        if (googlePayRadio.isSelected()) return "Google Pay";
        if (cardRadio.isSelected()) return "Credit / Debit Card";
        if (cashRadio.isSelected()) return "Cash";
        return "Apple Pay";
    }

    @FXML
    private void backToCart() throws IOException {
        App.setRoot("cart/cart");
    }

    private void show(Node n, boolean visible) {
        n.setVisible(visible);
        n.setManaged(visible);
    }

    private void updateDeliveryMap() {
        if (deliveryMap != null) {
            show(deliveryMap, deliveryRadio.isSelected() && isValidDeliveryAddress(addressField.getText()));
        }
    }

    private void updateAddressVisibility() {
        show(addressBox, deliveryRadio.isSelected());
        show(deliveryAddressInputBox, deliveryRadio.isSelected() && !customerNeedsDetails);
        addressLabel.setText(deliveryRadio.isSelected() ? "Delivery Address" : "Customer Address");
        updateDeliveryMap();
    }

    private boolean isValidDeliveryAddress(String address) {
        // Require a numbered street, locality, and a US ZIP code for the preview.
        if (address == null) return false;
        String[] parts = address.trim().split(",", 2);
        if (parts.length < 2 || !parts[0].trim().matches("\\d+\\s+.+")) return false;

        String localityAndZip = parts[1].trim();
        if (!localityAndZip.matches("(?s).+\\b\\d{5}(?:-\\d{4})?\\s*$")) return false;
        String locality = localityAndZip.replaceFirst("\\b\\d{5}(?:-\\d{4})?\\s*$", "")
                .replaceFirst("(?i),?\\s+[A-Z]{2}$", "").trim();
        return locality.length() >= 2;
    }
}
