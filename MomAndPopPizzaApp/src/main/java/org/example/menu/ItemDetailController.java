package org.example.menu;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntConsumer;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.App;
import org.example.model.Cart;
import org.example.model.MenuData;
import org.example.model.MenuItem;
import org.example.model.Session;

public class ItemDetailController {
    @FXML private ImageView imageView;
    @FXML private Label nameLabel, descriptionLabel, priceLabel;
    @FXML private VBox toppingsBox, sidesBox;
    @FXML private GridPane optionsGrid;

    private final Map<String, Integer> toppingCounts = new LinkedHashMap<>();
    private final Map<MenuItem, Integer> sideCounts = new LinkedHashMap<>();

    @FXML
    public void initialize() {
        MenuItem item = Session.selectedItem;
        if (item == null) return;

        nameLabel.setText(item.name());
        descriptionLabel.setText(item.description());
        priceLabel.setText(String.format("$%.2f", item.price()));

        InputStream in = App.class.getResourceAsStream("images/" + item.imageFile());
        if (in != null) imageView.setImage(new Image(in));

        if (item.category() == MenuItem.Category.PIZZA) {
            for (String t : List.of("Extra Cheese", "Pepperoni", "Mushrooms", "Olives", "Onions")) {
                toppingCounts.put(t, 0);
                toppingsBox.getChildren().add(counterRow(t, v -> toppingCounts.put(t, v)));
            }
            for (MenuItem s : MenuData.ITEMS) {
                if (s.category() != MenuItem.Category.SIDE) continue;
                sideCounts.put(s, 0);
                sidesBox.getChildren().add(counterRow(s.name(), v -> sideCounts.put(s, v)));
            }
        } else {
            optionsGrid.setVisible(false);
            optionsGrid.setManaged(false);
        }
    }

    private HBox counterRow(String text, IntConsumer onChange) {
        int[] n = {0};
        Label name = new Label(text);
        name.setMinWidth(120);
        Label count = new Label("0");
        count.setMinWidth(20);
        Button minus = new Button("-");
        Button plus = new Button("+");

        minus.setOnAction(e -> {
            n[0] = Math.max(0, n[0] - 1);
            count.setText(String.valueOf(n[0]));
            onChange.accept(n[0]);
        });
        plus.setOnAction(e -> {
            n[0]++;
            count.setText(String.valueOf(n[0]));
            onChange.accept(n[0]);
        });

        HBox row = new HBox(10, name, minus, count, plus);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    @FXML
    private void backToMenu() throws IOException {
        App.setRoot("menu/menu");
    }

    @FXML
    private void addToCart() throws IOException {
        Cart.add(Session.selectedItem, 1);
        for (Map.Entry<MenuItem, Integer> e : sideCounts.entrySet()) {
            if (e.getValue() > 0) Cart.add(e.getKey(), e.getValue());
        }
        App.setRoot("menu/menu");
    }
}