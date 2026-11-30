package org.example.login;

import javafx.fxml.FXML;
import org.example.App;

import java.io.IOException;


public class CreateAccountController {

    @FXML
    public void goLogin() throws IOException {
        App.setRoot("login/login");
    }

    @FXML
    public void handleCreateAccount() throws IOException {
        App.setRoot("home/home");
    }
}
