package org.example;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {

        VBox root = new VBox();
        root.setPadding(new Insets(5));
        Label title = new Label("JavaFX");
        Button button = new Button();
 ;       Label mysql;


        /* try {
             Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/LordOfTheRings?user=python&password=$tarWar$&useSSL=false&allowPublicKeyRetrieval=true");
             mysql = new Label("Driver found and connected");

        } catch (SQLException e) {
            mysql = new Label("An error has occurred: " + e.getMessage());
        }*/

        // root.getChildren().addAll(title, mysql); temp doing this cuz sql shit isnt connected
        Stage stage = new Stage();
        URL url = App.class.getResource( "/" + "Homepage.fxml");
        FXMLLoader loader = new FXMLLoader(url);
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.show();
    }
}
