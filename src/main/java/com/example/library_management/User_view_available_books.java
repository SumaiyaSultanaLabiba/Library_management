package com.example.library_management;


import Networking.Client;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import process.Book;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;


public class User_view_available_books
{
    @FXML
    private TilePane bookTilePane;
    @FXML
    private Button homeButton;
    @FXML
    private Button backButton;
    @FXML
    private Button aboutUsButton;

    public void initialize() {
        List<Book> books = new ArrayList<>();
        books= Client.getAllBooks();
        for (Book book : books) {
            VBox bookItem = createBookItem(book.getTitle(), book.getAuthor(), book.getHyperlink());
            bookTilePane.getChildren().add(bookItem);
        }
    }

    protected VBox createBookItem(String title, String author, String hyperlink) {
        VBox vBox = new VBox(10);
        vBox.setPrefWidth(220);
        vBox.setPrefHeight(150);

        vBox.setStyle("-fx-border-color: #444; -fx-background-color: #daa060; -fx-padding: 10;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-weight: bold;");
        Label authorLabel = new Label(author);
        titleLabel.setStyle("-fx-font-weight: bold;");

        Button moreButton = new Button("Read this book");
        moreButton.setOnAction(e -> {
            try {
                URI uri = new URI(hyperlink);
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().browse(uri);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

        });

        vBox.getChildren().addAll(titleLabel, authorLabel, moreButton);
        return vBox;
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

    @FXML
    protected void onBackButtonClick() throws IOException {
        javafx.scene.image.Image backgroundImage = new javafx.scene.image.Image(getClass().getResourceAsStream("/library.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Welcome.class.getResource("User_dashboard.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = (Stage) backButton.getScene().getWindow();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("User dashboard");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onAboutUsButtonClick() throws IOException {
        javafx.scene.image.Image backgroundImage = new Image(getClass().getResourceAsStream("/us.jpg"));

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

        Stage stage = (Stage) aboutUsButton.getScene().getWindow();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("About us");
        stage.setScene(scene);
        stage.show();
    }
}