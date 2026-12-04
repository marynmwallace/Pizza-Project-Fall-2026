package org.example.login;

// Handles sign-in and links to account creation or recovery.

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
        String employeeId = Users.normalizeEmployeeId(usernameField.getText());
        String password = passwordField.getText();
        if (!Users.isAcceptableID(employeeId) || password == null || password.isEmpty()) {
            errorLabel.setText("Enter a valid Employee ID and password.");
            return;
        }
        if (!Users.check(employeeId, password)) {
            errorLabel.setText("Employee ID or password is incorrect.");
            return;
        }
        Session.id = employeeId;
        App.setRoot("home/home");
    }
}
