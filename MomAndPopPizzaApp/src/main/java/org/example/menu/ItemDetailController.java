package org.example.menu;

// Displays an item and builds customized pizza orders.

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.App;
import org.example.components.Photos;
import org.example.model.Cart;
import org.example.model.MenuItem;
import org.example.model.Session;

public class ItemDetailController {
    @FXML private Label nameLabel, descriptionLabel;
    @FXML private StackPane heroPane;
    @FXML private HBox customizeBox;
    @FXML private VBox sizeBox;
    @FXML private Button addToCartButton;
    @FXML private ToggleButton customizeToggle;
    @FXML private RadioButton smallSize, mediumSize, largeSize, extraLargeSize;
    @FXML private RadioButton tomatoSauce, marinaraSauce, alfredoSauce;
    @FXML private RadioButton regularCrust, panCrust, thinCrust;
    @FXML private CheckBox pepperoniBox, baconBox, hamBox, anchovyBox, teriyakiChickenBox,
            onionBox, tomatoBox, basilBox, beefBox, mushroomBox, extraCheeseBox, sausageBox,
            bellPepperBox, oliveBox, bananaBox, pineappleBox, jalapenoBox;

    @FXML
    public void initialize() {
        MenuItem item = Session.selectedItem;
        if (item == null) return;
        nameLabel.setText(item.name());
        descriptionLabel.setText(item.description());
        heroPane.getChildren().setAll(Photos.of(item.photoKey(), "photo-hero"));
        boolean pizza = item.category() == MenuItem.Category.PIZZA;
        boolean drink = item.category() == MenuItem.Category.DRINK;
        boolean buildYourOwn = isBuildYourOwn(item);
        show(sizeBox, pizza || drink);
        setSizeLabels(drink);
        show(customizeToggle, pizza && !buildYourOwn);
        customizeToggle.setManaged(pizza && !buildYourOwn);
        show(addToCartButton, true);
        setInitialToppingSelections(item.includedToppings());
        updateMode();
    }

    @FXML
    private void updateMode() {
        boolean customize = isBuildYourOwn(Session.selectedItem) || customizeToggle.isSelected();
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

        if (item.category() == MenuItem.Category.DRINK) {
            String size = smallSize.isSelected() ? "Small" : largeSize.isSelected() ? "Large" : "Medium";
            String volume = smallSize.isSelected() ? "12 oz" : largeSize.isSelected() ? "32 oz" : "20 oz";
            double price = smallSize.isSelected() ? 1.49 : largeSize.isSelected() ? 3.49 : 2.49;
            MenuItem sizedDrink = item.forCart(item.name() + " (" + size + ", " + volume + ")", price);
            if (!Cart.add(sizedDrink, 1)) {
                new Alert(Alert.AlertType.INFORMATION, "There is not enough stock for that item.").showAndWait();
                return;
            }
            App.setRoot("menu/menu");
            return;
        }

        if (item.category() != MenuItem.Category.PIZZA) {
            if (!Cart.add(item, 1)) {
                new Alert(Alert.AlertType.INFORMATION, "There is not enough stock for that item.").showAndWait();
                return;
            }
            App.setRoot("menu/menu");
            return;
        }

        String size = smallSize.isSelected() ? "Small"
                : mediumSize.isSelected() ? "Medium"
                : largeSize.isSelected() ? "Large" : "Extra Large";
        double price = smallSize.isSelected() ? 6.99
                : mediumSize.isSelected() ? 10.00
                : largeSize.isSelected() ? 15.99 : 19.99;
        StringBuilder label = new StringBuilder(item.name()).append(" (").append(size);

        boolean buildYourOwn = isBuildYourOwn(item);
        boolean customize = buildYourOwn || customizeToggle.isSelected();
        if (buildYourOwn && selectedToppings().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Select at least one topping for your pizza.").showAndWait();
            return;
        }
        if (customize) {
            String sauce = alfredoSauce.isSelected() ? "Alfredo" : marinaraSauce.isSelected() ? "Marinara" : "Tomato";
            String crust = panCrust.isSelected() ? "Pan" : thinCrust.isSelected() ? "Thin" : "Regular";
            label.append(", ").append(crust).append(", ").append(sauce);
            List<String> extras = selectedToppings();
            if (!extras.isEmpty()) {
                label.append(" + ").append(String.join(", ", extras));
                long addedToppings = extras.stream()
                        .filter(topping -> !item.includedToppings().contains(topping)).count();
                price += addedToppings * 0.75;
            }
            if (alfredoSauce.isSelected()) price += 1.00;
            if (panCrust.isSelected()) price += 1.50;
        }
        label.append(")");
        if (!Cart.add(item.forCart(label.toString(), price), 1)) {
            new Alert(Alert.AlertType.INFORMATION, "One or more selected toppings are out of stock.").showAndWait();
            return;
        }
        App.setRoot("menu/menu");
    }

    private List<String> selectedToppings() {
        List<String> extras = new ArrayList<>();
        addIf(extras, pepperoniBox, "Pepperoni");
        addIf(extras, baconBox, "Bacon");
        addIf(extras, beefBox, "Beef");
        addIf(extras, sausageBox, "Sausage");
        addIf(extras, teriyakiChickenBox, "Teriyaki Chicken");
        addIf(extras, onionBox, "Onion");
        addIf(extras, tomatoBox, "Tomato");
        addIf(extras, basilBox, "Basil");
        addIf(extras, bellPepperBox, "Bell Pepper");
        addIf(extras, oliveBox, "Olives");
        addIf(extras, pineappleBox, "Pineapple");
        addIf(extras, hamBox, "Ham");
        addIf(extras, mushroomBox, "Mushroom");
        addIf(extras, bananaBox, "Banana Pepper");
        addIf(extras, jalapenoBox, "Jalapeno");
        addIf(extras, anchovyBox, "Anchovies");
        addIf(extras, extraCheeseBox, "Extra Cheese");
        return extras;
    }

    private void setInitialToppingSelections(List<String> includedToppings) {
        pepperoniBox.setSelected(includedToppings.contains("Pepperoni"));
        baconBox.setSelected(includedToppings.contains("Bacon"));
        hamBox.setSelected(includedToppings.contains("Ham"));
        anchovyBox.setSelected(includedToppings.contains("Anchovies"));
        teriyakiChickenBox.setSelected(includedToppings.contains("Teriyaki Chicken"));
        onionBox.setSelected(includedToppings.contains("Onion"));
        tomatoBox.setSelected(includedToppings.contains("Tomato"));
        basilBox.setSelected(includedToppings.contains("Basil"));
        beefBox.setSelected(includedToppings.contains("Beef"));
        mushroomBox.setSelected(includedToppings.contains("Mushroom"));
        extraCheeseBox.setSelected(includedToppings.contains("Extra Cheese"));
        sausageBox.setSelected(includedToppings.contains("Sausage"));
        bellPepperBox.setSelected(includedToppings.contains("Bell Pepper"));
        oliveBox.setSelected(includedToppings.contains("Olives"));
        bananaBox.setSelected(includedToppings.contains("Banana Pepper"));
        pineappleBox.setSelected(includedToppings.contains("Pineapple"));
        jalapenoBox.setSelected(includedToppings.contains("Jalapeno"));
    }

    private void addIf(List<String> extras, CheckBox box, String name) {
        if (box.isSelected()) extras.add(name);
    }

    private boolean isBuildYourOwn(MenuItem item) {
        return item != null && "Build Your Own Pizza".equals(item.name());
    }

    private void setSizeLabels(boolean drink) {
        if (drink) {
            smallSize.setText("Small · 12 oz · $1.49");
            mediumSize.setText("Medium · 20 oz · $2.49");
            largeSize.setText("Large · 32 oz · $3.49");
            show(extraLargeSize, false);
        } else {
            smallSize.setText("Small     10-inch Personal Pizza          $6.99");
            mediumSize.setText("Medium     12-inch 8 slice Pizza          $10.00");
            largeSize.setText("Large     16-inch 8 slice Pizza          $15.99");
            extraLargeSize.setText("Extra Large     18-inch 12 slice Pizza          $19.99");
            show(extraLargeSize, true);
        }
        if (mediumSize != null) mediumSize.setSelected(true);
    }

    private void show(javafx.scene.Node node, boolean visible) {
        node.setVisible(visible);
        node.setManaged(visible);
    }
}
