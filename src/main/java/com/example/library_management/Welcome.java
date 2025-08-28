package com.example.library_management;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class Welcome {
    @FXML
    private Button loginButton;
    @FXML
    private Button signupButton;
    @FXML
    private Text headlineText;
    @FXML
    private Button aboutUsButton;


    @FXML
    protected void onLoginButtonClick() throws IOException {

        Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Welcome.class.getResource("Login_as.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = (Stage) loginButton.getScene().getWindow();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("Login as.........");
        stage.setScene(scene);
        stage.show();
    }


    @FXML
    protected void onSignupButtonClick() throws IOException {

        Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Welcome.class.getResource("Signup_as.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = (Stage) loginButton.getScene().getWindow();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("Sign up as.........");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onAboutUsButtonClick() throws IOException {
        Image backgroundImage = new Image(getClass().getResourceAsStream("/us.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Welcome.class.getResource("About_us.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = (Stage) loginButton.getScene().getWindow();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("About us");
        stage.setScene(scene);
        stage.show();
    }
    }
