package com.example.library_management;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class Signup_as {
    @FXML
    private CheckBox checkAdmin;
    @FXML
    private CheckBox checkUser;
    @FXML
    private Button signupButton;
    @FXML
    private Button homeButton;

    @FXML
    protected void onSignupButtonClick() throws IOException {
        if(checkAdmin.isSelected() && !checkUser.isSelected())
        {
            Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

            BackgroundImage background = new BackgroundImage(
                    backgroundImage,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    new BackgroundSize(1500, 750, true, true, true, false)
            );

            FXMLLoader fxmlLoader = new FXMLLoader(Welcome.class.getResource("Signup_as_admin.fxml"));
            Parent fxmlContent = fxmlLoader.load();

            StackPane root = new StackPane();
            root.setBackground(new Background(background));
            root.getChildren().add(fxmlContent);

            Stage stage = (Stage) signupButton.getScene().getWindow();
            Scene scene = new Scene(root, 1500, 750);
            stage.setTitle("Sign up as admin");
            stage.setScene(scene);
            stage.show();
        }
        if(!checkAdmin.isSelected() && checkUser.isSelected())
        {
            Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

            BackgroundImage background = new BackgroundImage(
                    backgroundImage,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    new BackgroundSize(1500, 750, true, true, true, false)
            );

            FXMLLoader fxmlLoader = new FXMLLoader(Welcome.class.getResource("Signup_as_user.fxml"));
            Parent fxmlContent = fxmlLoader.load();

            StackPane root = new StackPane();
            root.setBackground(new Background(background));
            root.getChildren().add(fxmlContent);

            Stage stage = (Stage) signupButton.getScene().getWindow();
            Scene scene = new Scene(root, 1500, 750);
            stage.setTitle("Sign up as user");
            stage.setScene(scene);
            stage.show();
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
