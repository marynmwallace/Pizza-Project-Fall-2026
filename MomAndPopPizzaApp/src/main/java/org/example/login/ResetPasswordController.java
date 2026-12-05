package org.example.login;

// Checks recovery details and updates the account password.

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import org.example.App;
import org.example.model.Session;
import org.example.model.Users;

public class ResetPasswordController {
    @FXML private PasswordField newPasswordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label errorLabel;

    @FXML
    public void goBack() throws IOException {
        App.setRoot("login/verifyCode");
    }

    @FXML
    public void resetPassword() throws IOException {
        String newPassword = newPasswordField.getText();
        String confirm = confirmPasswordField.getText();

        if (newPassword == null || newPassword.isEmpty()
                || confirm == null || confirm.isEmpty()) {
            errorLabel.setText("Enter and confirm your new password.");
            return;
        }
        if (Session.resetEmployeeId == null) {
            errorLabel.setText("Start from Forgot Password again.");
            return;
        }
        if (!newPassword.equals(confirm)) {
            errorLabel.setText("New password and confirm password must match.");
            return;
        }
        Users.updatePassword(Session.resetEmployeeId, newPassword);
        Session.verificationCode = null;
        Session.resetEmployeeId = null;
        App.setRoot("login/login");
    }
}
