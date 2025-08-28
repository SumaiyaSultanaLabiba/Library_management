package com.example.library_management;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Image backgroundImage = new Image(getClass().getResourceAsStream("/welcome.jpg"));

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

        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("Gyanduar");
        stage.setScene(scene);
        stage.show();
    }



    public static void main(String[] args) {
        launch();
    }
}
