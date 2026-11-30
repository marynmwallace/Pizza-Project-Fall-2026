package org.example.home;

import java.io.IOException;
import javafx.fxml.FXML;
import org.example.App;

public class HomeController {
    @FXML
    public void placeOrder() throws IOException {
        App.setRoot("menu/menu");
    }
}