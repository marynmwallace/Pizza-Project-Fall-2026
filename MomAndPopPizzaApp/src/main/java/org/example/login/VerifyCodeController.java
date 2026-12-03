package org.example.login;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.App;
import org.example.model.Session;

public class VerifyCodeController {
    @FXML private TextField codeField;
    @FXML private Label errorLabel;
    @FXML private Label hintLabel;

    @FXML
    public void initialize() {
        StringBuilder hint = new StringBuilder();
        if (Session.resetEmail != null) {
            hint.append("Enter the 6-digit code sent to ").append(Session.resetEmail).append(".");
        }
        if (Session.verificationCode != null) {
            if (hint.length() > 0) hint.append(" ");
            hint.append("Demo code (no e-mail is sent): ").append(Session.verificationCode);
        }
        hintLabel.setText(hint.toString());
    }

    @FXML
    public void goBack() throws IOException {
        App.setRoot("login/forgotPassword");
    }

    @FXML
    public void verifyCode() throws IOException {
        String entered = codeField.getText() == null ? "" : codeField.getText().trim();
        if (entered.isEmpty()) {
            errorLabel.setText("Enter the verification code.");
            return;
        }
        if (Session.verificationCode == null || !Session.verificationCode.equals(entered)) {
            errorLabel.setText("That code is not valid. Try again.");
            return;
        }
        App.setRoot("login/resetPassword");
    }
}
