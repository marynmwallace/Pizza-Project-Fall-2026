package org.example.components;

// Creates the navigation icons and switches between app sections.

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import org.example.App;
import org.example.model.Session;

public class NavbarController {
    @FXML private ToggleButton homeBtn, menuBtn, cartBtn, accountBtn;

    @FXML
    public void initialize() {
        homeBtn.setGraphic(icon("M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z"));
        menuBtn.setGraphic(icon("M3 13h2v-2H3v2zm0 4h2v-2H3v2zm0-8h2V7H3v2zm4 4h14v-2H7v2zm0 4h14v-2H7v2zM7 7v2h14V7H7z"));
        cartBtn.setGraphic(icon("M7 18c-1.1 0-1.99.9-1.99 2S5.9 22 7 22s2-.9 2-2-.9-2-2-2zM1 2v2h2l3.6 7.59-1.35 2.45c-.16.28-.25.61-.25.96 0 1.1.9 2 2 2h12v-2H7.42c-.14 0-.25-.11-.25-.25l.03-.12.9-1.63h7.45c.75 0 1.41-.41 1.75-1.03l3.58-6.49c.08-.14.12-.31.12-.48 0-.55-.45-1-1-1H5.21l-.94-2H1zm16 16c-1.1 0-1.99.9-1.99 2s.89 2 1.99 2 2-.9 2-2-.9-2-2-2z"));
        accountBtn.setGraphic(icon("M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"));

        String nav = Session.nav == null ? "home" : Session.nav;
        if ("menu".equals(nav)) menuBtn.setSelected(true);
        else if ("cart".equals(nav)) cartBtn.setSelected(true);
        else if ("account".equals(nav)) accountBtn.setSelected(true);
        else homeBtn.setSelected(true);
    }

    private StackPane icon(String path) {
        SVGPath svg = new SVGPath();
        svg.setContent(path);
        svg.setFill(Color.web("#292929"));
        svg.setScaleX(1.3);
        svg.setScaleY(1.3);
        svg.getStyleClass().add("nav-icon");
        StackPane wrap = new StackPane(svg);
        wrap.setAlignment(Pos.CENTER);
        wrap.setMinSize(30, 30);
        wrap.setPrefSize(30, 30);
        wrap.setMaxSize(30, 30);
        wrap.getStyleClass().add("nav-icon-wrap");
        return wrap;
    }

    @FXML public void goHome() throws IOException { App.setRoot("home/home"); }
    @FXML public void goMenu() throws IOException { App.setRoot("menu/menu"); }
    @FXML public void goCart() throws IOException { App.setRoot("cart/cart"); }
    @FXML public void goAccount() throws IOException { App.setRoot("account/accountLogin"); }
}
