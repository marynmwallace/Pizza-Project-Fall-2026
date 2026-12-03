package org.example.login;

import java.io.IOException;
import java.util.Random;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.Session;
import org.example.model.Users;

public class ForgotPasswordController {
    @FXML private TextField idField;
    @FXML private Label errorLabel;

    @FXML
    public void goLogin() throws IOException {
        App.setRoot("login/login");
    }

    @FXML
    public void sendCode() throws IOException {
        String id = idField.getText();
        if (!Users.isAcceptableID(id)) {
            errorLabel.setText("Enter at least 6 characters.");
            return;
        }

        String code = String.format("%06d", new Random().nextInt(1_000_000));
        Session.resetEmail = id;
        Session.verificationCode = code;
        App.setRoot("login/verifyCode");
    }
}
