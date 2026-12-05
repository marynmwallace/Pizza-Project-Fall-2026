package org.example.menu;

// Updates one menu card and its cart quantity controls.

import java.io.IOException;
import javafx.scene.control.Alert;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import org.example.App;
import org.example.components.Photos;
import org.example.model.Cart;
import org.example.model.MenuItem;
import org.example.model.Session;

public class MenuItemController {
    @FXML private StackPane photoPane;
    @FXML private Label nameLabel;
    @FXML private HBox counterBox;
    @FXML private Label countLabel;

    private MenuItem item;

    public void setData(MenuItem item) {
        this.item = item;
        nameLabel.setText(item.name());
        photoPane.getChildren().setAll(Photos.of(item.photoKey(), "photo-card"));
        refresh();
    }

    private void refresh() {
        int q = Cart.getQty(item);
        counterBox.setVisible(q > 0);
        counterBox.setManaged(q > 0);
        countLabel.setText(String.valueOf(q));
        MenuController.refreshCartButton();
    }

    @FXML private void plus() {
        if (!Cart.add(item, 1)) {
            new Alert(Alert.AlertType.INFORMATION, "There is not enough stock for that item.").showAndWait();
        }
        refresh();
    }
    @FXML private void minus()     { Cart.decrementMatching(item); refresh(); }
    @FXML private void clearItem() { Cart.removeMatching(item);    refresh(); }

    @FXML
    private void select() throws IOException {
        Session.selectedItem = item;
        App.setRoot("menu/itemdetail");
    }
}
