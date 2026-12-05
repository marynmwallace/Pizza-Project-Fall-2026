package org.example.account;

// Checks the account access form and opens the account screen.

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.Session;
import org.example.model.Users;
import java.io.IOException;

public class AccountLoginController {
    private static final String ADMIN_ID = "999999";
    private static final String ADMIN_PASSWORD = "adminPassword";

    @FXML private TextField  usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    public void handleAccountLogin() throws IOException {
        String employeeId = Users.normalizeEmployeeId(usernameField.getText());
        String password = passwordField.getText();
        if (!ADMIN_ID.equals(employeeId) || !ADMIN_PASSWORD.equals(password)) {
            errorLabel.setText("Admin ID or password is incorrect.");
            return;
        }
        Session.adminAccessId = employeeId;
        App.setRoot("account/account");
    }
}
