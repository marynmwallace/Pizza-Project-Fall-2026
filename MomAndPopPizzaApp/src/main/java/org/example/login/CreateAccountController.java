package org.example.login;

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
        String id = employeeID.getText();
        String pass = password.getText();
        String confirm = confirmPassword.getText();

        //Needs a check for invalid ID
        if (!Users.isAcceptableEmail(emailValue) || pass == null || pass.isEmpty() || confirm == null || confirm.isEmpty()) {
            errorLabel.setText("Enter at least 8 characters for e-mail, plus password and confirm password.");
            return;
        }
        if (!pass.equals(confirm)) {
            errorLabel.setText("Password and confirm password must match.");
            return;
        }
        if (Users.exists(id)) {
            errorLabel.setText("An account with that e-mail already exists.");
            return;
        }

        Users.register(id, pass, emailValue);
        Session.id = emailValue;
        App.setRoot("home/home");
    }
}
