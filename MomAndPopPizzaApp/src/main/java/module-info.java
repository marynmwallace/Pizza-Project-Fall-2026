// Exposes app packages and lets FXML access the screen controllers.
module org.example {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example to javafx.fxml;
    exports org.example;
    exports org.example.account;
    opens org.example.account to javafx.fxml;
    exports org.example.cart;
    opens org.example.cart to javafx.fxml;
    exports org.example.login;
    opens org.example.login to javafx.fxml;
    exports org.example.menu;
    opens org.example.menu to javafx.fxml;
    exports org.example.home;
    opens org.example.home to javafx.fxml;
    exports org.example.components;
    opens org.example.components to javafx.fxml;
    exports org.example.model;
    opens org.example.model to javafx.fxml;
}
