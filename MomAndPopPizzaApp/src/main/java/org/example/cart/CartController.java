package org.example.cart;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import org.example.App;
import org.example.model.Cart;
import org.example.model.MenuItem;

public class CartController {
    @FXML private VBox itemsBox, receiptBox;
    @FXML private Label emptyLabel, itemCountLabel;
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
        emptyLabel.setVisible(empty);
        emptyLabel.setManaged(empty);
        clearButton.setDisable(empty);
        checkoutButton.setDisable(empty);
        itemCountLabel.setText("Your Cart (" + Cart.totalCount()
                + (Cart.totalCount() == 1 ? " item)" : " items)"));
    }

    // thumbnail | name + price | -/count/+
    private HBox makeRow(MenuItem item, int qty) {
        ImageView thumb = new ImageView();
        thumb.setFitWidth(70);
        thumb.setFitHeight(70);
        thumb.setPreserveRatio(true);
        InputStream in = App.class.getResourceAsStream("images/" + item.imageFile());
        if (in != null) thumb.setImage(new Image(in));

        Label name = new Label(item.name());
        name.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");
        Label price = new Label(String.format("$%.2f each", item.price()));
        price.setStyle("-fx-text-fill: black;");
        VBox info = new VBox(4, name, price);
        info.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(info, Priority.ALWAYS);

        Button minus = new Button("-");
        Label count = new Label(String.valueOf(qty));
        count.setStyle("-fx-text-fill: black;");
        Button plus = new Button("+");
        minus.setOnAction(ev -> { Cart.decrement(item); render(); });
        plus.setOnAction(ev -> { Cart.add(item, 1); render(); });
        HBox controls = new HBox(8, minus, count, plus);
        controls.setAlignment(Pos.CENTER);

        HBox row = new HBox(15, thumb, info, controls);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(8));
        row.setStyle("-fx-border-color: #bbbbbb; -fx-border-radius: 8; -fx-background-color: white; -fx-background-radius: 8;");
        return row;
    }

    private HBox receiptLine(String left, String right, boolean bold) {
        Label l = new Label(left);
        Label r = new Label(right);
        String style = "-fx-text-fill: black;" + (bold ? " -fx-font-weight: bold;" : "");
        l.setStyle(style);
        r.setStyle(style);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return new HBox(l, spacer, r);
    }

    @FXML private void clearCart() { Cart.clear(); render(); }

    @FXML
    private void goCheckout() throws IOException {
        App.setRoot("cart/checkout");
    }
}