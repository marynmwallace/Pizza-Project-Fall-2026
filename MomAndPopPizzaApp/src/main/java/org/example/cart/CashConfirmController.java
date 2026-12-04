package org.example.cart;

// Confirms cash orders after checking the employee ID.

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.Order;
import org.example.model.Session;

public class CashConfirmController {
    private static final String AUTHORIZED_EMPLOYEE_ID = "123456";

    @FXML private TextField employeeIdField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;
    @FXML private Label orderHintLabel;

    @FXML
    public void initialize() {
        Order order = Session.draftOrder;
        if (order != null) {
            orderHintLabel.setText("Order " + order.id + "  •  "
                    + String.format("$%.2f", order.total) + " due in cash  •  "
                    + order.orderType + "  •  " + order.timeWindow);
        }
    }

    @FXML
    public void backToCheckout() throws IOException {
        App.setRoot("cart/checkout");
    }

    @FXML
    public void confirmCash() throws IOException {
        if (employeeIdField.getText() == null || employeeIdField.getText().isBlank()
                || passwordField.getText() == null || passwordField.getText().isBlank()) {
            errorLabel.setText("Enter employee ID and password.");
            return;
        }
        if (!AUTHORIZED_EMPLOYEE_ID.equals(employeeIdField.getText().trim())) {
            errorLabel.setText("Employee ID is not authorized.");
            return;
        }
        if (Session.draftOrder == null) {
            errorLabel.setText("No cash order is waiting for confirmation.");
            return;
        }
        Session.commitDraftOrder();
        App.setRoot("cart/confirmation");
    }
}
