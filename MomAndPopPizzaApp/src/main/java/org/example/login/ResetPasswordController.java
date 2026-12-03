package org.example.login;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import org.example.App;
import org.example.model.Session;
import org.example.model.Users;

public class ResetPasswordController {
    @FXML private PasswordField oldPasswordField;
    @FXML private PasswordField newPasswordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label errorLabel;

    @FXML
    public void goBack() throws IOException {
        App.setRoot("login/verifyCode");
    }

    @FXML
    public void resetPassword() throws IOException {
        String oldPassword = oldPasswordField.getText();
        String newPassword = newPasswordField.getText();
        String confirm = confirmPasswordField.getText();

        if (oldPassword == null || oldPassword.isEmpty()
                || newPassword == null || newPassword.isEmpty()
                || confirm == null || confirm.isEmpty()) {
            errorLabel.setText("Fill in old password, new password, and confirm password.");
            return;
        }
        if (Session.resetEmail == null) {
            errorLabel.setText("Start from Forgot Password again.");
            return;
        }
        if (Users.exists(Session.resetEmail) && !Users.check(Session.resetEmail, oldPassword)) {
            errorLabel.setText("Old password does not match this account.");
            return;
        }
        if (!newPassword.equals(confirm)) {
            errorLabel.setText("New password and confirm password must match.");
            return;
        }
        if (newPassword.equals(oldPassword)) {
            errorLabel.setText("Choose a new password that is different from the old one.");
            return;
        }

        Users.updatePassword(Session.resetEmail, newPassword);
        Session.verificationCode = null;
        Session.resetEmail = null;
        App.setRoot("login/login");
    }
}
