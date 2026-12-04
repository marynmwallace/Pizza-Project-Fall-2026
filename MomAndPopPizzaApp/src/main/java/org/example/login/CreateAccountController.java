package org.example.login;

// Validates new account details and registers the account.

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.Session;
import org.example.model.Users;

public class CreateAccountController {
    @FXML private TextField email;
    @FXML private TextField employeeID;
    @FXML private PasswordField password;
    @FXML private PasswordField confirmPassword;
    @FXML private Label errorLabel;

    @FXML
    public void goLogin() throws IOException {
        App.setRoot("login/login");
    }

    @FXML
    public void handleCreateAccount() throws IOException {
        String emailValue = Users.normalize(email.getText());
        String employeeIdValue = Users.normalizeEmployeeId(employeeID.getText());
        String pass = password.getText();
        String confirm = confirmPassword.getText();

        if (!Users.isAcceptableEmail(emailValue) || !Users.isAcceptableID(employeeIdValue)
                || pass == null || pass.isEmpty() || confirm == null || confirm.isEmpty()) {
            errorLabel.setText("Enter a valid e-mail, a 6-digit Employee ID, and both password fields.");
            return;
        }
        if (!pass.equals(confirm)) {
            errorLabel.setText("Password and confirm password must match.");
            return;
        }
        if (Users.exists(employeeIdValue)) {
            errorLabel.setText("An account with that Employee ID already exists.");
            return;
        }
        if (Users.emailExists(emailValue)) {
            errorLabel.setText("An account with that e-mail already exists.");
            return;
        }

        Users.register(employeeIdValue, pass, emailValue);
        Session.id = employeeIdValue;
        Session.email = emailValue;
        App.setRoot("home/home");
    }
}
