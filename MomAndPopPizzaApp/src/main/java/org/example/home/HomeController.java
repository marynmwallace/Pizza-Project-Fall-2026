package org.example.home;

// Builds the featured pizza cards and handles home-screen actions.

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.App;
import org.example.components.Photos;
import org.example.model.MenuData;
import org.example.model.MenuItem;
import org.example.model.Session;

public class HomeController {
    @FXML private HBox featuredRow;

    @FXML
    public void initialize() {
        featuredRow.getChildren().clear();
        for (MenuItem item : MenuData.ITEMS) {
            if (!item.featured()) continue;
            featuredRow.getChildren().add(featuredCard(item));
        }
    }

    private StackPane featuredCard(MenuItem item) {
        StackPane photo = new StackPane(Photos.of(item.photoKey(), "photo-featured"));
        photo.getStyleClass().add("featured-photo");
        HBox.setHgrow(photo, Priority.ALWAYS);

        Label caption = new Label(item.name() + "  →");
        caption.getStyleClass().add("featured-caption");
        caption.setMaxWidth(Double.MAX_VALUE);
        StackPane.setAlignment(caption, Pos.BOTTOM_CENTER);

        StackPane card = new StackPane(photo, caption);
        card.getStyleClass().add("featured-card");
        HBox.setHgrow(card, Priority.ALWAYS);
        card.setOnMouseClicked(e -> open(item));
        return card;
    }

    private void open(MenuItem item) {
        Session.selectedItem = item;
        try {
            App.setRoot("menu/itemdetail");
        } catch (IOException ignored) {
        }
    }

    @FXML
    public void placeOrder() throws IOException {
        App.setRoot("menu/menu");
    }
}
