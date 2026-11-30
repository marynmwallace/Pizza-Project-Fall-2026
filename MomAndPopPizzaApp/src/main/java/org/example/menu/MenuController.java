package org.example.menu;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.HBox;
import org.example.App;
import org.example.model.MenuData;
import org.example.model.MenuItem;
import org.example.model.MenuItem.Category;

public class MenuController {
    @FXML private HBox pizzaRow;
    @FXML private HBox sideRow;
    @FXML private HBox drinkRow;

    @FXML
    public void initialize() throws IOException {
        fillRow(pizzaRow, Category.PIZZA);
        fillRow(sideRow, Category.SIDE);
        fillRow(drinkRow, Category.DRINK);
    }

    private void fillRow(HBox row, Category category) throws IOException {
        for (MenuItem item : MenuData.ITEMS) {
            if (item.category() != category) continue;
            FXMLLoader loader = new FXMLLoader(App.class.getResource("menu/menuitem.fxml"));
            Parent card = loader.load();
            ((MenuItemController) loader.getController()).setData(item);
            row.getChildren().add(card);
        }
    }

    @FXML
    private void goCustomPizza() throws IOException {
        App.setRoot("menu/custompizza");
    }
}