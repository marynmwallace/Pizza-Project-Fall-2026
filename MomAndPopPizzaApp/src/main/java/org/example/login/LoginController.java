package org.example.login;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.Session;
import org.example.model.Users;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    public void goCreateAccount() throws IOException {
        App.setRoot("login/createAccount");
    }

    @FXML
    public void goForgotPassword() throws IOException {
        App.setRoot("login/forgotPassword");
    }

    @FXML
    public void handleLogin() throws IOException {
        String email = Users.normalize(usernameField.getText());
        String password = passwordField.getText();
        if (!Users.isAcceptable(email) || password == null || password.isEmpty()) {
            errorLabel.setText("Enter at least 8 characters for e-mail, plus a password.");
            return;
        }
        if (Users.exists(email) && !Users.check(email, password)) {
            errorLabel.setText("E-mail or password is incorrect.");
            return;
        }
        if (!Users.exists(email)) {
            Users.register(email, password);
        }
        Session.email = email;
        App.setRoot("home/home");
    }
}
