package org.example.cart;

// Shows the outcome and summary of the latest order.

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.App;
import org.example.model.Order;
import org.example.model.Session;

public class ConfirmationController {
    @FXML private Label messageLabel;
    @FXML private Label detailLabel;

    @FXML
    public void initialize() {
        Order order = Session.lastOrder;
        if (order == null) {
            messageLabel.setText("No recent order was found.");
            detailLabel.setText("");
            return;
        }
        messageLabel.setText("Thanks! Your " + order.paymentMethod + " payment went through.");
        detailLabel.setText("Order " + order.id + "  •  " + order.orderType
                + "  •  " + order.timeWindow + "  •  "
                + String.format("$%.2f", order.total));
    }

    @FXML
    public void viewReceipt() throws IOException {
        App.setRoot("cart/receipt");
    }

    @FXML
    public void goHome() throws IOException {
        App.setRoot("home/home");
    }
}
