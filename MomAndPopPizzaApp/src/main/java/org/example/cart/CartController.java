package org.example.cart;

// Builds cart rows, totals, and the empty-cart view.

import java.io.IOException;
import java.util.Map;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import org.example.App;
import org.example.components.Photos;
import org.example.model.Cart;
import org.example.model.MenuItem;

public class CartController {
    @FXML private VBox itemsBox, receiptBox, emptyPane;
    @FXML private ScrollPane filledPane;
    @FXML private Label itemCountLabel;
    @FXML private Button clearButton, checkoutButton;

    @FXML
    public void initialize() { render(); }

    private void render() {
        itemsBox.getChildren().clear();
        receiptBox.getChildren().clear();

        for (Map.Entry<MenuItem, Integer> e : Cart.lines().entrySet()) {
            MenuItem item = e.getKey();
            int qty = e.getValue();
            itemsBox.getChildren().add(makeRow(item, qty));
            receiptBox.getChildren().add(receiptLine(item.name() + " x" + qty,
                    String.format("$%.2f", item.price() * qty), false));
        }

        receiptBox.getChildren().add(new Separator());
        receiptBox.getChildren().add(receiptLine("Subtotal",
                String.format("$%.2f", Cart.subtotal()), true));

        boolean empty = Cart.totalCount() == 0;
        emptyPane.setVisible(empty);
        emptyPane.setManaged(empty);
        filledPane.setVisible(!empty);
        filledPane.setManaged(!empty);
        if (!empty) {
            itemCountLabel.setText("Your Cart (" + Cart.totalCount()
                    + (Cart.totalCount() == 1 ? " item)" : " items)"));
        }
    }

    private HBox makeRow(MenuItem item, int qty) {
        Region thumb = Photos.of(item.photoKey(), "photo-thumb");

        Label name = new Label(item.name());
        name.getStyleClass().add("card-heading");
        Label price = new Label(String.format("$%.2f each", item.price()));
        price.getStyleClass().add("card-copy");
        VBox info = new VBox(4, name, price);
        info.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(info, Priority.ALWAYS);

        Button minus = new Button("-");
        Label count = new Label(String.valueOf(qty));
        count.getStyleClass().add("card-copy");
        Button plus = new Button("+");
        minus.setOnAction(ev -> { Cart.decrement(item); render(); });
        plus.setOnAction(ev -> {
            if (!Cart.add(item, 1)) showOutOfStock();
            render();
        });
        HBox controls = new HBox(8, minus, count, plus);
        controls.setAlignment(Pos.CENTER);

        HBox row = new HBox(15, thumb, info, controls);
        row.setAlignment(Pos.CENTER_LEFT);
        row.getStyleClass().add("cream-card");
        return row;
    }

    private HBox receiptLine(String left, String right, boolean bold) {
        Label l = new Label(left);
        Label r = new Label(right);
        l.getStyleClass().add(bold ? "card-heading" : "card-copy");
        r.getStyleClass().add(bold ? "card-heading" : "card-copy");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return new HBox(l, spacer, r);
    }

    @FXML private void clearCart() { Cart.clearAndReturnToInventory(); render(); }
    @FXML private void goMenu() throws IOException { App.setRoot("menu/menu"); }
    @FXML private void goCheckout() throws IOException { App.setRoot("cart/checkout"); }

    private void showOutOfStock() {
        new Alert(Alert.AlertType.INFORMATION, "There is not enough stock for that item.").showAndWait();
    }
}
