package org.example.account;

// Handles account logout and deletion actions.

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import org.example.App;
import org.example.model.Employee;
import org.example.model.Session;
import org.example.model.databases.Databases;

public class AccountController {
    @FXML private Button deleteAccountButton;
    @FXML private Label accountNameLabel, accountIdLabel;

    @FXML
    public void initialize() {
        Employee account = Databases.findEmployee(Session.id);
        if (account == null) {
            accountNameLabel.setText("No signed-in user account");
            accountIdLabel.setText("Sign in as a user before deleting an account.");
            deleteAccountButton.setDisable(true);
            deleteAccountButton.setText("No User Account");
        } else {
            accountNameLabel.setText("Account e-mail: " + account.getEmail());
            accountIdLabel.setText("Employee ID: #" + account.getId());
        }
        if (account != null && account.isAdmin()) {
            deleteAccountButton.setDisable(true);
            deleteAccountButton.setText("Admin Access Only");
            deleteAccountButton.setTooltip(new Tooltip(
                    "The admin account grants access; sign in as a user account to delete that account."));
        }
    }

    @FXML
    public void onLogout() throws IOException {
        Session.id = null;
        Session.adminAccessId = null;
        App.setRoot("login/login");
    }

    @FXML
    public void onDeleteAccount() throws IOException {
        if (Session.id == null || Databases.isAdmin(Session.id)) {
            new Alert(Alert.AlertType.INFORMATION,
                    "Sign in as the user account to delete. Admin access is only used to open this screen.").showAndWait();
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete this employee account? This cannot be undone.", ButtonType.CANCEL, ButtonType.OK);
        confirmation.setHeaderText("Delete Account");
        if (confirmation.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) return;

        if (!Databases.removeEmployee(Session.id)) {
            new Alert(Alert.AlertType.INFORMATION, "This account cannot be deleted.").showAndWait();
            return;
        }
        Session.id = null;
        Session.adminAccessId = null;
        App.setRoot("login/login");
    }
}
