package org.example.menu;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import org.example.App;
import org.example.components.Photos;
import org.example.model.Cart;
import org.example.model.MenuItem;
import org.example.model.Session;
import org.example.model.databases.Databases;

public class ItemDetailController {
    @FXML private Label nameLabel, descriptionLabel;
    @FXML private StackPane heroPane;
    @FXML private HBox customizeBox;
    @FXML private ToggleButton customizeToggle;
    @FXML private RadioButton smallSize, mediumSize, largeSize;
    @FXML private RadioButton tomatoSauce, marinaraSauce, alfredoSauce;
    @FXML private RadioButton regularCrust, panCrust, thinCrust;
    @FXML private CheckBox pepperoniBox, hamBox, anchovyBox, beefBox, mushroomBox,
            extraCheeseBox, sausageBox, bananaBox, pineappleBox, jalapenoBox;

    @FXML
    public void initialize() {
        MenuItem item = Session.selectedItem;
        if (item == null) return;
        nameLabel.setText(item.name());
        descriptionLabel.setText(item.description());
        heroPane.getChildren().setAll(Photos.of(item.photoKey(), "photo-hero"));
        boolean pizza = item.category() == MenuItem.Category.PIZZA;
        customizeToggle.setDisable(!pizza);
        updateMode();
    }

    @FXML
    private void updateMode() {
        boolean customize = customizeToggle.isSelected();
        customizeBox.setVisible(customize);
        customizeBox.setManaged(customize);
    }

    @FXML
    private void updatePrice() {
        // Size labels already include prices; totals are computed on add.
    }

    @FXML
    private void backToMenu() throws IOException {
        App.setRoot("menu/menu");
    }

    @FXML
    private void addToCart() throws IOException {
        MenuItem item = Session.selectedItem;
        if (item == null) return;

        if (item.category() != MenuItem.Category.PIZZA) {
            Cart.add(item, 1);
            App.setRoot("menu/menu");
            return;
        }

        String size = smallSize.isSelected() ? "Small" : largeSize.isSelected() ? "Large" : "Medium";
        double price = smallSize.isSelected() ? 6.99 : largeSize.isSelected() ? 15.99 : 10.00;
        StringBuilder label = new StringBuilder(item.name()).append(" (").append(size);

        if (customizeToggle.isSelected()) {
            String sauce = alfredoSauce.isSelected() ? "Alfredo" : marinaraSauce.isSelected() ? "Marinara" : "Tomato";
            String crust = panCrust.isSelected() ? "Pan" : thinCrust.isSelected() ? "Thin" : "Regular";
            label.append(", ").append(crust).append(", ").append(sauce);
            List<String> extras = selectedToppings();
            if (!extras.isEmpty()) {
                label.append(" -- ").append(String.join(", ", extras));
                price += extras.size() * 0.75;
            }
            if (alfredoSauce.isSelected()) price += 1.00;
            if (panCrust.isSelected()) price += 1.50;
        }
        label.append(")");
        Cart.add(item.forCart(label.toString(), price), 1);
        App.setRoot("cart/cart");
    }

    private List<String> selectedToppings() {
        List<String> extras = new ArrayList<>();
        addIf(extras, pepperoniBox, "Pepperoni");
        addIf(extras, beefBox, "Beef");
        addIf(extras, sausageBox, "Sausage");
        addIf(extras, pineappleBox, "Pineapple");
        addIf(extras, hamBox, "Ham");
        addIf(extras, mushroomBox, "Mushroom");
        addIf(extras, bananaBox, "Banana Pepper");
        addIf(extras, jalapenoBox, "Jalapeno");
        addIf(extras, anchovyBox, "Anchovies");
        addIf(extras, extraCheeseBox, "Extra Cheese");
        return extras;
    }

    private void addIf(List<String> extras, CheckBox box, String name) {
        if (box.isSelected()) extras.add(name);
        Databases.updateStock(name, -1);
    }
}
