package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginpageController {

    @FXML private PasswordField passwordField;
    @FXML private Label statusLabel;

    @FXML
    private void handleLogin(ActionEvent event) throws IOException {
        String password = passwordField.getText();

        // change this to your real password
        if (!"john1234".equals(password)) {
            statusLabel.setText("Wrong password!");
            return;
        }

        Parent root = FXMLLoader.load(getClass().getResource("/com/example/jaxeme/view/main.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
