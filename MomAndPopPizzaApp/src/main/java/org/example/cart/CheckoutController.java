package org.example.cart;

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
import javafx.scene.layout.VBox;
import org.example.App;
import org.example.model.Cart;
import org.example.model.MenuItem;
import org.example.model.Order;
import org.example.model.Session;

public class CheckoutController {
    private static final double TAX_RATE = 0.08;
    private static final double DELIVERY_FEE = 3.99;

    @FXML private RadioButton deliveryRadio, pickupRadio, applePayRadio, googlePayRadio, cardRadio, cashRadio;
    @FXML private VBox addressBox, cardBox, summaryBox;
    @FXML private TextField addressField, cardNumberField, expiryField;
    @FXML private PasswordField cvvField;
    @FXML private Label errorLabel, timeLabel, cashHintLabel;
    @FXML private ComboBox<String> timeSlotBox;
    @FXML private Button confirmButton;

    @FXML
    public void initialize() {
        updateOrderType();
        updatePayment();
    }

    @FXML
    private void updateOrderType() {
        show(addressBox, deliveryRadio.isSelected());
        timeLabel.setText(deliveryRadio.isSelected() ? "Delivery window" : "Pickup window");
        fillTimeWindows();
        updateSummary();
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
        if (deliveryRadio.isSelected() && addressField.getText().isBlank()) {
            errorLabel.setText("Enter a delivery address.");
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
}
