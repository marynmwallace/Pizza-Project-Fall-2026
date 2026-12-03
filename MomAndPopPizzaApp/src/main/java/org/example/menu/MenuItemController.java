package org.example.menu;

import java.io.IOException;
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
    }

    @FXML private void plus() {
        if(item.checkInStock(1)) {
            Cart.add(item, 1);
            item.updateStock(-1);
            refresh();
        }
    }

    @FXML private void minus() {
        Cart.decrement(item);
        item.updateStock(1);
        refresh();
    }

    @FXML private void clearItem() {
        item.updateStock(Cart.getQty(item));
        Cart.remove(item);
        refresh();
    }

    @FXML
    private void select() throws IOException {
        Session.selectedItem = item;
        App.setRoot("menu/itemdetail");
    }
}
