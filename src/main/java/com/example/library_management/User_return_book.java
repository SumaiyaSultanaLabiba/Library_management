package com.example.library_management;


import Networking.Client;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import process.IssuedBook;
import javafx.scene.control.Label;
import java.io.IOException;


public class User_return_book
{
    @FXML
    private TextField bookIDTextField;
    @FXML
    private TextField titleTextField;
    @FXML
    private TextField authorTextField;
    @FXML
    private TextField userNameTextField;
    @FXML
    private TextField dateTextField;
    @FXML
    private Button returnButton;
    @FXML
    private Label validityLabel;
    @FXML
    private Button homeButton;
    @FXML
    private Button backButton;
    @FXML
    private Button aboutUsButton;

    @FXML
    protected void onReturnButtonClick() throws IOException {
        String bookID = bookIDTextField.getText();
        String title = titleTextField.getText();
        String author = authorTextField.getText();
        String userName=userNameTextField.getText();
        String date = dateTextField.getText();

        IssuedBook book = new IssuedBook(bookID, title, author, userName, date);
        if(bookID.isEmpty() || title.isEmpty() || author.isEmpty() || userName.isEmpty() || date.isEmpty()){validityLabel.setText("Please fill all the fields");}
        else
        {
            if(Client.returnIssuedBook(bookID)) validityLabel.setText("Book returned");
            else validityLabel.setText("Cannot return");
        }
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