package org.example.login;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.App;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    public void goCreateAccount() throws IOException {
        App.setRoot("login/createAccount");
    }

    @FXML
    public void handleLogin() throws IOException {
        if (!usernameField.getText().isEmpty() && !passwordField.getText().isEmpty()) {
            App.setRoot("home/home"); // temporary: change to "home" once that page exists
        } else {
            errorLabel.setText("Enter a username and password.");
        }
    }
}