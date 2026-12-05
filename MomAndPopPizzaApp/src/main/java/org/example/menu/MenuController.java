package org.example.menu;

// Loads menu items into their category rows.

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.GridPane;
import org.example.App;
import org.example.model.MenuData;
import org.example.model.Cart;
import org.example.model.MenuItem;
import org.example.model.MenuItem.Category;
import org.example.model.Session;

public class MenuController {
    private static MenuController activeController;
    @FXML private GridPane pizzaGrid;
    @FXML private GridPane sideGrid;
    @FXML private GridPane drinkGrid;
    @FXML private HBox customPizzaCounterBox;
    @FXML private Label customPizzaCountLabel;
    @FXML private Button proceedToCartButton, decrementCustomPizzaButton, clearCustomPizzaButton;
    @FXML private Button createCustomPizzaButton, createCustomPizzaLabelButton,
            incrementCustomPizzaButton;

    @FXML
    public void initialize() throws IOException {
        activeController = this;
        fillGrid(pizzaGrid, Category.PIZZA);
        fillGrid(sideGrid, Category.SIDE);
        fillGrid(drinkGrid, Category.DRINK);
        proceedToCartButton.setOnAction(event -> navigateToCart());
        createCustomPizzaButton.setOnAction(event -> openCustomPizza());
        createCustomPizzaLabelButton.setOnAction(event -> openCustomPizza());
        incrementCustomPizzaButton.setOnAction(event -> openCustomPizza());
        decrementCustomPizzaButton.setOnAction(event -> decrementCustomPizza());
        clearCustomPizzaButton.setOnAction(event -> clearCustomPizza());
        refreshCartControls();
    }

    static void refreshCartButton() {
        if (activeController != null) activeController.refreshCartControls();
    }

    private void refreshCartControls() {
        boolean hasItems = Cart.totalCount() > 0;
        proceedToCartButton.setVisible(hasItems);
        proceedToCartButton.setManaged(hasItems);
        int customPizzaQty = Cart.getQty(MenuData.buildYourOwn());
        customPizzaCountLabel.setText(String.valueOf(customPizzaQty));
        customPizzaCounterBox.setVisible(customPizzaQty > 0);
        customPizzaCounterBox.setManaged(customPizzaQty > 0);
    }

    private void navigateToCart() {
        try {
            App.setRoot("cart/cart");
        } catch (IOException e) {
            throw new RuntimeException("Could not open the cart", e);
        }
    }

    private void fillGrid(GridPane grid, Category category) throws IOException {
        int itemIndex = 0;
        for (MenuItem item : MenuData.ITEMS) {
            if (item.category() != category) continue;
            FXMLLoader loader = new FXMLLoader(App.class.getResource("menu/menuItem.fxml"));
            Parent card = loader.load();
            ((MenuItemController) loader.getController()).setData(item);
            grid.add(card, itemIndex % 3, itemIndex / 3);
            itemIndex++;
        }
    }

    private void openCustomPizza() {
        Session.selectedItem = MenuData.buildYourOwn();
        try {
            App.setRoot("menu/itemdetail");
        } catch (IOException e) {
            throw new RuntimeException("Could not open custom pizza details", e);
        }
    }

    @FXML
    public void decrementCustomPizza() {
        Cart.decrementMatching(MenuData.buildYourOwn());
        refreshCartControls();
    }

    @FXML
    public void clearCustomPizza() {
        Cart.removeMatching(MenuData.buildYourOwn());
        refreshCartControls();
    }
}
