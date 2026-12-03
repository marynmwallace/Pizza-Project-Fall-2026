package org.example.account;

import javafx.fxml.FXML;
import org.example.App;
import java.io.IOException;

public class AccountController {

    @FXML
    public void onLogout() throws IOException {
        App.setRoot("login/login");
    }

    @FXML
    public void onDeleteAccount() {
        // TODO: add confirmation popup and delete logic
        //Use Databases.removeEmployee(Session.id) -Maryn
    }
}