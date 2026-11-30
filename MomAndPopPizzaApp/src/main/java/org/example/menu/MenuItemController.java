package org.example.menu;

import java.io.IOException;
import java.io.InputStream;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import org.example.App;
import org.example.model.Cart;
import org.example.model.MenuItem;
import org.example.model.Session;

public class MenuItemController {
    @FXML private ImageView imageView;
    @FXML private Label nameLabel;
    @FXML private HBox counterBox;
    @FXML private Label countLabel;

    private MenuItem item;

    // Called by MenuController right after the card is loaded
    public void setData(MenuItem item) {
        this.item = item;
        nameLabel.setText(item.name());

        InputStream in = App.class.getResourceAsStream("images/" + item.imageFile());
        if (in != null) {
            imageView.setImage(new Image(in));
        }
        refresh();
    }

    private void refresh() {
        int q = Cart.getQty(item);
        counterBox.setVisible(q > 0);
        counterBox.setManaged(q > 0);
        countLabel.setText(String.valueOf(q));
    }

    @FXML private void plus()      { Cart.add(item, 1);    refresh(); }
    @FXML private void minus()     { Cart.decrement(item); refresh(); }
    @FXML private void clearItem() { Cart.remove(item);    refresh(); }

    @FXML
    private void select() throws IOException {
        Session.selectedItem = item;
        App.setRoot("menu/itemdetail");
    }
}