package com.example.jaxeme;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.awt.*;
import java.io.IOException;
import java.util.Objects;


public class mainApplication extends Application {


    @Override
    public void start(Stage mystage) throws Exception {
        Parent root =FXMLLoader.load(getClass().getResource("/com/example/jaxeme/view/loginpage.fxml"));
        //Group groot = new Group();
        Scene scene = new Scene(root);
        AnchorPane broot = new AnchorPane();




        Image icon = new Image(
                getClass().getResourceAsStream("/com/example/jaxeme/image/jaxel.jpg"));
        mystage.getIcons().add(icon);
        mystage.setTitle("Jaxel's Inventory Monitoring System");
        scene.getStylesheets().add(getClass().getResource("/com/example/jaxeme/css/app.css").toExternalForm());
        mystage.setScene(scene);
        mystage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
