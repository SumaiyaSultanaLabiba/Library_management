package com.example.library_management;


import FileHandling.UserFile;
import Networking.Client;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class Login_as_admin {
    @FXML
    private TextField nameTextField;
    @FXML
    private TextField passwordTextField;
    @FXML
    private Button loginButton;
    @FXML
    private Label validityLabel;
    @FXML
    private Button homeButton;


    @FXML
    protected void onLoginButtonClick() throws IOException {
        String userName=nameTextField.getText();
        String pass=passwordTextField.getText();
        if(Client.validateUser("admin",userName,pass))

        {
            Admin_dashboard.adminName=userName;
            Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

            BackgroundImage background = new BackgroundImage(
                    backgroundImage,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    new BackgroundSize(1500, 750, true, true, true, false)
            );

            FXMLLoader fxmlLoader = new FXMLLoader(Welcome.class.getResource("Admin_dashboard.fxml"));
            Parent fxmlContent = fxmlLoader.load();


            StackPane root = new StackPane();
            root.setBackground(new Background(background));
            root.getChildren().add(fxmlContent);

            Stage stage = (Stage) loginButton.getScene().getWindow();
            Scene scene = new Scene(root, 1500, 750);
            stage.setTitle("Admin dashboard");
            stage.setScene(scene);
            stage.show();
        }
        else
        {
            validityLabel.setText("Invalid login");
        }

    }

    @FXML
    protected void onHomeButtonClick() throws IOException {
        javafx.scene.image.Image backgroundImage = new javafx.scene.image.Image(getClass().getResourceAsStream("/welcome.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Welcome.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = new Stage();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("Gyanduar");
        stage.setScene(scene);
        stage.show();
    }
}
