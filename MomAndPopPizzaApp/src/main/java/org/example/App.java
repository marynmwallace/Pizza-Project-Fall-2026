package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.model.databases.Databases;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("login/login"), 920, 600);
        scene.getStylesheets().add(App.class.getResource("styles.css").toExternalForm());
        stage.setTitle("Mom & Pop Pizza");
        stage.setScene(scene);
        stage.show();
        Databases databases = new Databases(); //Initializes all the databases
    }

    public static void setRoot(String fxml) throws IOException {
        if (fxml.startsWith("home")) org.example.model.Session.nav = "home";
        else if (fxml.startsWith("menu")) org.example.model.Session.nav = "menu";
        else if (fxml.startsWith("cart")) org.example.model.Session.nav = "cart";
        else if (fxml.startsWith("account")) org.example.model.Session.nav = "account";
        scene.setRoot(loadFXML(fxml));
    }

    public static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}