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
import process.IssuedBook;

import java.io.IOException;
import java.util.List;

public class Admin_view_issued_books {

    @FXML
    private TilePane bookTilePane;
    @FXML
    private Button homeButton;
    @FXML
    private Button backButton;
    @FXML
    private Button aboutUsButton;

    public void loadIssuedBooks() {
        List<IssuedBook> books = Client.getIssuedBooks();
        for (IssuedBook book : books) {
            VBox bookItem = createBookItem(
                    book.getBookId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getUserName(),
                    book.getDate()
            );
            bookTilePane.getChildren().add(bookItem);
        }
    }

    protected VBox createBookItem(String ID, String title, String author, String userName, String date) {
        VBox vBox = new VBox(10);
        vBox.setPrefWidth(220);
        vBox.setPrefHeight(150);

        vBox.setStyle("-fx-border-color: #444; -fx-background-color: #daa060; -fx-padding: 10;");

        Label IDLabel = new Label(ID);
        IDLabel.setStyle("-fx-font-weight: bold;");
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-weight: bold;");
        Label authorLabel = new Label(author);
        authorLabel.setStyle("-fx-font-weight: bold;");
        Label userNameLabel = new Label("Borrower: "+userName);
        userNameLabel.setStyle("-fx-font-weight: bold;");
        Label dateLabel = new Label("Borrowed at: "+date);
        dateLabel.setStyle("-fx-font-weight: bold;");

        vBox.getChildren().addAll(IDLabel, titleLabel, authorLabel, userNameLabel, dateLabel);
        return vBox;
    }

    @FXML
    protected void onHomeButtonClick() throws IOException {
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

    @FXML
    protected void onBackButtonClick() throws IOException {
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

        Stage stage = (Stage) backButton.getScene().getWindow();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("Admin dashboard");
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

        Stage stage = (Stage) aboutUsButton.getScene().getWindow();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("About us");
        stage.setScene(scene);
        stage.show();
    }

}
