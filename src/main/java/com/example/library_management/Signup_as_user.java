package com.example.library_management;

import FileHandling.UserRequestFile;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import process.UserRequest;

import java.io.IOException;

public class Signup_as_user {

    @FXML
    private TextField nameTextField;
    @FXML
    private TextField passwordTextField;
    @FXML
    private TextField confirmPasswordTextField;
    @FXML
    private Button requestButton;
    @FXML
    private Label validityLabel;
    @FXML
    private Button homeButton;

    @FXML
    protected void onRequestButtonClick()
    {
        if(!passwordTextField.getText().equals(confirmPasswordTextField.getText()))
        {
            validityLabel.setText("Passwords do not match");
        }
        else
        {
            if(nameTextField.getText().isEmpty() || passwordTextField.getText().isEmpty() || confirmPasswordTextField.getText().isEmpty()||UserRequestFile.checkUser(nameTextField.getText(), passwordTextField.getText())) return;
            UserRequestFile.addRequest(new UserRequest(nameTextField.getText(), passwordTextField.getText()));
            validityLabel.setText("Request sent");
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
