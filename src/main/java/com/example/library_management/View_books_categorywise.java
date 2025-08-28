package com.example.library_management;


import Networking.Client;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import process.Book;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;


public class View_books_categorywise
{
    @FXML
    private AnchorPane rootPane;
    @FXML
    private Button homeButton;
    @FXML
    private Button backButton;
    @FXML
    private Button aboutUsButton;
    @FXML
    private Button banglaLiterature;
    @FXML
    private Button englishLiterature;
    @FXML
    private Button otherLiteratures;
    @FXML
    private Button tafsir;
    @FXML
    private Button sirat;
    @FXML
    private Button islamicMotivation;
    @FXML
    private Button islamicLogistics;
    @FXML
    private Button lifehacks;
    @FXML
    private Button translations;
    @FXML
    private Label headlineLabel;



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

    @FXML
    protected void onBanglaButtonClick() throws IOException {
        headlineLabel.setText("Bangla Literature");
        List<Book> books = new ArrayList<>();
        books= Client.getBooksByCategory("Bangla literature");
        /// ///
        javafx.scene.control.ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(950, 610);
        bookScrollPane.setContent(bookTilePane);
        AnchorPane.setTopAnchor(bookScrollPane, 100.0);
        AnchorPane.setRightAnchor(bookScrollPane, 320.0);
        bookScrollPane.setPrefSize(950, 610);
        rootPane.getChildren().add(bookScrollPane);
        /// ///
        for (Book book : books) {
            VBox bookItem = createBookItem(book.getTitle(), book.getAuthor(), book.getHyperlink());
            bookTilePane.getChildren().add(bookItem);
        }
    }

    @FXML
    protected void onEnglishButtonClick() throws IOException {
        headlineLabel.setText("English Literature");
        List<Book> books = new ArrayList<>();
        books= Client.getBooksByCategory("English literature");
        /// ///
        javafx.scene.control.ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(950, 610);
        bookScrollPane.setContent(bookTilePane);
        AnchorPane.setTopAnchor(bookScrollPane, 100.0);
        AnchorPane.setRightAnchor(bookScrollPane, 320.0);
        bookScrollPane.setPrefSize(950, 610);
        rootPane.getChildren().add(bookScrollPane);
        /// ///
        for (Book book : books) {
            VBox bookItem = createBookItem(book.getTitle(), book.getAuthor(), book.getHyperlink());
            bookTilePane.getChildren().add(bookItem);
        }
    }

    @FXML
    protected void onOtherButtonClick() throws IOException {
        headlineLabel.setText("Other Literatures");
        List<Book> books = new ArrayList<>();
        books= Client.getBooksByCategory("Other literatures");
        /// ///
        javafx.scene.control.ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(950, 610);
        bookScrollPane.setContent(bookTilePane);
        AnchorPane.setTopAnchor(bookScrollPane, 100.0);
        AnchorPane.setRightAnchor(bookScrollPane, 320.0);
        bookScrollPane.setPrefSize(950, 610);
        rootPane.getChildren().add(bookScrollPane);
        /// ///
        for (Book book : books) {
            VBox bookItem = createBookItem(book.getTitle(), book.getAuthor(), book.getHyperlink());
            bookTilePane.getChildren().add(bookItem);
        }
    }

    @FXML
    protected void onTafsirButtonClick() throws IOException {
        headlineLabel.setText("Tafsir Collection");
        List<Book> books = new ArrayList<>();
        books= Client.getBooksByCategory("Tafsir");
        /// ///
        javafx.scene.control.ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(950, 610);
        bookScrollPane.setContent(bookTilePane);
        AnchorPane.setTopAnchor(bookScrollPane, 100.0);
        AnchorPane.setRightAnchor(bookScrollPane, 320.0);
        bookScrollPane.setPrefSize(950, 610);
        rootPane.getChildren().add(bookScrollPane);
        /// ///
        for (Book book : books) {
            VBox bookItem = createBookItem(book.getTitle(), book.getAuthor(), book.getHyperlink());
            bookTilePane.getChildren().add(bookItem);
        }
    }

    @FXML
    protected void onSiratButtonClick() throws IOException {
        headlineLabel.setText("Sirat Collection");
        List<Book> books = new ArrayList<>();
        books= Client.getBooksByCategory("Sirat");
        /// ///
        javafx.scene.control.ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(950, 610);
        bookScrollPane.setContent(bookTilePane);
        AnchorPane.setTopAnchor(bookScrollPane, 100.0);
        AnchorPane.setRightAnchor(bookScrollPane, 320.0);
        bookScrollPane.setPrefSize(950, 610);
        rootPane.getChildren().add(bookScrollPane);
        /// ///
        for (Book book : books) {
            VBox bookItem = createBookItem(book.getTitle(), book.getAuthor(), book.getHyperlink());
            bookTilePane.getChildren().add(bookItem);
        }
    }

    @FXML
    protected void onMotivationButtonClick() throws IOException {
        headlineLabel.setText("Islamic Motivation");
        List<Book> books = new ArrayList<>();
        books= Client.getBooksByCategory("Islamic motivation");
        /// ///
        javafx.scene.control.ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(950, 610);
        bookScrollPane.setContent(bookTilePane);
        AnchorPane.setTopAnchor(bookScrollPane, 100.0);
        AnchorPane.setRightAnchor(bookScrollPane, 320.0);
        bookScrollPane.setPrefSize(950, 610);
        rootPane.getChildren().add(bookScrollPane);
        /// ///
        for (Book book : books) {
            VBox bookItem = createBookItem(book.getTitle(), book.getAuthor(), book.getHyperlink());
            bookTilePane.getChildren().add(bookItem);
        }
    }

    @FXML
    protected void onLogisticsButtonClick() throws IOException {
        headlineLabel.setText("Islamic Logistics");
        List<Book> books = new ArrayList<>();
        books= Client.getBooksByCategory("Islamic logistics");
        /// ///
        javafx.scene.control.ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(950, 610);
        bookScrollPane.setContent(bookTilePane);
        AnchorPane.setTopAnchor(bookScrollPane, 100.0);
        AnchorPane.setRightAnchor(bookScrollPane, 320.0);
        bookScrollPane.setPrefSize(950, 610);
        rootPane.getChildren().add(bookScrollPane);
        /// ///
        for (Book book : books) {
            VBox bookItem = createBookItem(book.getTitle(), book.getAuthor(), book.getHyperlink());
            bookTilePane.getChildren().add(bookItem);
        }
    }

    @FXML
    protected void onLifehacksButtonClick() throws IOException {
        headlineLabel.setText("Life Hacks");
        List<Book> books = new ArrayList<>();
        books= Client.getBooksByCategory("Life hacks");
        /// ///
        javafx.scene.control.ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(950, 610);
        bookScrollPane.setContent(bookTilePane);
        AnchorPane.setTopAnchor(bookScrollPane, 100.0);
        AnchorPane.setRightAnchor(bookScrollPane, 320.0);
        bookScrollPane.setPrefSize(950, 610);
        rootPane.getChildren().add(bookScrollPane);
        /// ///
        for (Book book : books) {
            VBox bookItem = createBookItem(book.getTitle(), book.getAuthor(), book.getHyperlink());
            bookTilePane.getChildren().add(bookItem);
        }
    }

    @FXML
    protected void onTranslationsButtonClick() throws IOException {
        headlineLabel.setText("Translated from Other Languages");
        List<Book> books = new ArrayList<>();
        books= Client.getBooksByCategory("Translations");
        /// ///
        javafx.scene.control.ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(950, 610);
        bookScrollPane.setContent(bookTilePane);
        AnchorPane.setTopAnchor(bookScrollPane, 100.0);
        AnchorPane.setRightAnchor(bookScrollPane, 320.0);
        bookScrollPane.setPrefSize(950, 610);
        rootPane.getChildren().add(bookScrollPane);
        /// ///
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
}