package org.example.cart;

import java.io.IOException;
import java.util.Map;
import javafx.fxml.FXML;
import javafx.scene.Node;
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

public class CheckoutController {
    private static final double TAX_RATE = 0.08;      // placeholder: set your local rate
    private static final double DELIVERY_FEE = 3.99;  // placeholder

    @FXML private RadioButton deliveryRadio, cardRadio;
    @FXML private VBox addressBox, cardBox, summaryBox;
    @FXML private TextField addressField, cardNumberField, expiryField;
    @FXML private PasswordField cvvField;
    @FXML private Label errorLabel;

    @FXML
    public void initialize() {
        updateOrderType();
        updatePayment();
    }

    @FXML
    private void updateOrderType() {
        show(addressBox, deliveryRadio.isSelected());
        updateSummary();
    }

    @FXML
    private void updatePayment() {
        show(cardBox, cardRadio.isSelected());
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
        if (cardRadio.isSelected() && (cardNumberField.getText().isBlank()
                || expiryField.getText().isBlank() || cvvField.getText().isBlank())) {
            errorLabel.setText("Enter your card details.");
            return;
        }
        errorLabel.setText("");
        Cart.clear();
        App.setRoot("home/home"); // TODO: order confirmation page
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