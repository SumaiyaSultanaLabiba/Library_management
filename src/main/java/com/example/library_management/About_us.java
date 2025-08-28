package com.example.library_management;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class About_us {
    @FXML
    private Label L1;
    @FXML
    private Label L2;
    @FXML
    private Label L3;
    @FXML
    private Label L4;
    @FXML
    private Label L5;
    @FXML
    private Label L6;
    @FXML
    private Label L7;
    @FXML
    private Label L8;
    @FXML
    private Label L9;
    @FXML
    private Button homeButton;

    @FXML
    public void initialize() {
        Label[] labels = {L1, L2, L3, L4, L5, L6, L7, L8, L9};
        String[] text={"Assalamu Alaikum",
                "This is our Open Source Library.",
                "Created by us (2305040 and 2305044) as our term project.",
                "Think it as your personal library.",
                "Act like an Admin to control management.",
                "Or simply be a bookworm absorbed in books.",
                "Before you leave the library,",
                "Make sure you have browsed through every shelf.",
                "Thanks a lot for being with us!"};
        Timeline timeline = new Timeline();

        for (int i = 0; i < labels.length; i++) {
            int finalI = i;
            KeyFrame keyFrame = new KeyFrame(
                    Duration.seconds(i + 1),
                    event -> labels[finalI].setText(text[finalI])
            );
            timeline.getKeyFrames().add(keyFrame);
        }

        timeline.play();
    }

    @FXML
    protected void onHomeButtonClicked() throws IOException {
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

        Stage stage = new Stage();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("Gyanduar");
        stage.setScene(scene);
        stage.show();
    }
}
