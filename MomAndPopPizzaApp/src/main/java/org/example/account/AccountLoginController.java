package org.example.account;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.App;
import java.io.IOException;

public class AccountLoginController {

    @FXML private TextField  usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    public void handleAccountLogin() throws IOException {
        if(!usernameField.getText().isEmpty() && !passwordField.getText().isEmpty()){
            App.setRoot("account/account");
        } else  {
            errorLabel.setText("Enter a username and password.");
        }
    }
}
