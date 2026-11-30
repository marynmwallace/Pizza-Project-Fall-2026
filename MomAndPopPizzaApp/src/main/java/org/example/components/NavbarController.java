package org.example.components;

import java.io.IOException;
import javafx.fxml.FXML;
import org.example.App;

public class NavbarController {
    @FXML public void goHome() throws IOException { App.setRoot("home/home"); }
    @FXML public void goMenu() throws IOException { App.setRoot("menu/menu"); }
    @FXML public void goCart() throws IOException { App.setRoot("cart/cart"); }
    @FXML public void goAccount() throws IOException { App.setRoot("account/accountLogin"); }
}