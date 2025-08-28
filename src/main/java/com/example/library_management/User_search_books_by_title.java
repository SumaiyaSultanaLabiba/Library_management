package com.example.library_management;

import Networking.Client;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Side;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import FileHandling.BookFile;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import process.Book;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;


public class User_search_books_by_title
{
    @FXML
    private Label headlineLabel;
    @FXML
    private AnchorPane rootPane;
    @FXML
    private TextField titleTextField;
    @FXML
    private Button searchButton;
    @FXML
    private Button homeButton;
    @FXML
    private Button backButton;
    @FXML
    private Button aboutUsButton;


    private ContextMenu suggestionPopup = new ContextMenu();

    @FXML
    public void initialize() {
        List<Book> allBooks = Client.getAllBooks();

        titleTextField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null || newVal.isEmpty()) {
                suggestionPopup.hide();
            } else {
                List<javafx.scene.control.MenuItem> matchedTitles = allBooks.stream()
                        .map(Book::getTitle)
                        .distinct()
                        .filter(title -> title.toLowerCase().startsWith(newVal.toLowerCase()))
                        .map(title -> {
                            javafx.scene.control.MenuItem item = new MenuItem(title);
                            item.setOnAction(e -> {
                                titleTextField.setText(title);
                                suggestionPopup.hide();
                            });
                            return item;
                        })
                        .toList();

                if (!matchedTitles.isEmpty()) {
                    suggestionPopup.getItems().setAll(matchedTitles);
                    if (!suggestionPopup.isShowing()) {
                        suggestionPopup.show(titleTextField, Side.BOTTOM, 0, 0);
                    }
                } else {
                    suggestionPopup.hide();
                }
            }
        });
    }


    @FXML
    protected void onSearchButtonClick()
    {
        List<Book> books = BookFile.getAllBooks();
        String title = titleTextField.getText().trim();
        List<Book> relatedBooks = new ArrayList<>();

        for (Book book : books)
        {
            if (book.getTitle().trim().equalsIgnoreCase(title))
            {
                relatedBooks.add(book);
            }
        }

        ScrollPane bookScrollPane = new ScrollPane();
        TilePane bookTilePane = new TilePane();
        bookTilePane.setStyle("-fx-background-color: #3d251e");
        bookTilePane.setPrefSize(750, 650);
        bookScrollPane.setContent(bookTilePane);

        AnchorPane.setTopAnchor(bookScrollPane, 50.0);
        AnchorPane.setRightAnchor(bookScrollPane, 20.0);
        bookScrollPane.setPrefSize(750, 650);

        rootPane.getChildren().add(bookScrollPane);

        for (Book book : relatedBooks) {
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