package org.example.cart;

// Builds a receipt from the latest completed order.

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import org.example.App;
import org.example.model.Order;
import org.example.model.Session;

public class ReceiptController {
    @FXML private Label headerLabel;
    @FXML private Label footerLabel;
    @FXML private VBox linesBox;

    @FXML
    public void initialize() {
        Order order = Session.lastOrder;
        if (order == null) {
            headerLabel.setText("No receipt is available.");
            footerLabel.setText("");
            return;
        }

        headerLabel.setText("Mom & Pop Pizza  •  Order " + order.id + "\n"
                + order.placedAt + "  •  " + order.orderType + "  •  " + order.timeWindow + "\n"
                + order.address + "  •  Paid with " + order.paymentMethod);

        for (Order.Line line : order.lines) {
            linesBox.getChildren().add(row(line.name + " x" + line.qty, String.format("$%.2f", line.amount), false));
        }
        linesBox.getChildren().add(row("Subtotal", String.format("$%.2f", order.subtotal), false));
        if (order.deliveryFee > 0) {
            linesBox.getChildren().add(row("Delivery fee", String.format("$%.2f", order.deliveryFee), false));
        }
        linesBox.getChildren().add(row("Tax", String.format("$%.2f", order.tax), false));
        linesBox.getChildren().add(row("Total", String.format("$%.2f", order.total), true));
        footerLabel.setText("Keep this receipt for your records.");
    }

    private HBox row(String left, String right, boolean bold) {
        Label l = new Label(left);
        Label r = new Label(right);
        String style = "-fx-text-fill: #1a1a1a;" + (bold ? " -fx-font-weight: bold;" : "");
        l.setStyle(style);
        r.setStyle(style);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return new HBox(l, spacer, r);
    }

    @FXML
    public void goBack() throws IOException {
        App.setRoot("cart/confirmation");
    }

    @FXML
    public void goHome() throws IOException {
        App.setRoot("home/home");
    }
}
