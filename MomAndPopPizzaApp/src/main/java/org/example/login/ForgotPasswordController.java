package org.example.login;

// Looks up an account by Employee ID and starts password recovery.

import java.io.IOException;
import java.util.Random;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.Session;
import org.example.model.Users;

public class ForgotPasswordController {
    @FXML private TextField employeeIdField;
    @FXML private Label errorLabel;

    @FXML
    public void goLogin() throws IOException {
        App.setRoot("login/login");
    }

    @FXML
    public void sendCode() throws IOException {
        String employeeId = Users.normalizeEmployeeId(employeeIdField.getText());
        if (!Users.isAcceptableID(employeeId)) {
            errorLabel.setText("Enter a valid Employee ID.");
            return;
        }

        if (!Users.exists(employeeId)) {
            errorLabel.setText("No account was found for that Employee ID.");
            return;
        }

        String code = String.format("%06d", new Random().nextInt(1_000_000));
        Session.resetEmployeeId = employeeId;
        Session.verificationCode = code;
        App.setRoot("login/verifyCode");
    }
}
