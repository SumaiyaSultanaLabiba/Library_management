package com.example.library_management;


import Networking.Client;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class Admin_add_book {
    @FXML
    private Button addButton;
    @FXML
    private TextField bookTitleTextField;
    @FXML
    private TextField bookAuthorTextField;
    @FXML
    private TextField bookIDTextField;
    @FXML
    private TextField bookHyperlinkTextField;
    @FXML
    private Label validityLabel;
    @FXML
    private Button homeButton;
    @FXML
    private Button backButton;
    @FXML
    private Button aboutUsButton;
    @FXML
    private Button viewAllBooksButton;
    @FXML
    private CheckBox banglaLiterature;
    @FXML
    private CheckBox englishLiterature;
    @FXML
    private CheckBox otherLiteratures;
    @FXML
    private CheckBox tafsir;
    @FXML
    private CheckBox sirat;
    @FXML
    private CheckBox islamicMotivation;
    @FXML
    private CheckBox islamicLogistics;
    @FXML
    private CheckBox lifehacks;
    @FXML
    private CheckBox translations;

    @FXML
    protected void onAddButtonClick()
    {
        String title=bookTitleTextField.getText();
        String author=bookAuthorTextField.getText();
        String id=bookIDTextField.getText();
        String catgeory;
        if(banglaLiterature.isSelected() && !englishLiterature.isSelected() && !otherLiteratures.isSelected() && !tafsir.isSelected() && !sirat.isSelected() && !islamicMotivation.isSelected() && !islamicLogistics.isSelected() && !lifehacks.isSelected() && !translations.isSelected()) {catgeory="Bangla literature";}
        else if(!banglaLiterature.isSelected() && englishLiterature.isSelected() && !otherLiteratures.isSelected() && !tafsir.isSelected() && !sirat.isSelected() && !islamicMotivation.isSelected() && !islamicLogistics.isSelected() && !lifehacks.isSelected() && !translations.isSelected()) {catgeory="English literature";}
        else if(!banglaLiterature.isSelected() && !englishLiterature.isSelected() && otherLiteratures.isSelected() && !tafsir.isSelected() && !sirat.isSelected() && !islamicMotivation.isSelected() && !islamicLogistics.isSelected() && !lifehacks.isSelected() && !translations.isSelected()) {catgeory="Other literatures";}
        else if(!banglaLiterature.isSelected() && !englishLiterature.isSelected() && !otherLiteratures.isSelected() && tafsir.isSelected() && !sirat.isSelected() && !islamicMotivation.isSelected() && !islamicLogistics.isSelected() && !lifehacks.isSelected() && !translations.isSelected()) {catgeory="Tafsir";}
        else if(!banglaLiterature.isSelected() && !englishLiterature.isSelected() && !otherLiteratures.isSelected() && !tafsir.isSelected() && sirat.isSelected() && !islamicMotivation.isSelected() && !islamicLogistics.isSelected() && !lifehacks.isSelected() && !translations.isSelected()) {catgeory="Sirat";}
        else if(!banglaLiterature.isSelected() && !englishLiterature.isSelected() && !otherLiteratures.isSelected() && !tafsir.isSelected() && !sirat.isSelected() && islamicMotivation.isSelected() && !islamicLogistics.isSelected() && !lifehacks.isSelected() && !translations.isSelected()) {catgeory="Islamic motivation";}
        else if(!banglaLiterature.isSelected() && !englishLiterature.isSelected() && !otherLiteratures.isSelected() && !tafsir.isSelected() && !sirat.isSelected() && !islamicMotivation.isSelected() && islamicLogistics.isSelected() && !lifehacks.isSelected() && !translations.isSelected()) {catgeory="Islamic logistics";}
        else if(!banglaLiterature.isSelected() && !englishLiterature.isSelected() && !otherLiteratures.isSelected() && !tafsir.isSelected() && !sirat.isSelected() && !islamicMotivation.isSelected() && !islamicLogistics.isSelected() && lifehacks.isSelected() && !translations.isSelected()) {catgeory="Lifehacks";}
        else if(!banglaLiterature.isSelected() && !englishLiterature.isSelected() && !otherLiteratures.isSelected() && !tafsir.isSelected() && !sirat.isSelected() && !islamicMotivation.isSelected() && !islamicLogistics.isSelected() && !lifehacks.isSelected() && translations.isSelected()) {catgeory="Translations";}
        else {validityLabel.setText("Select one category"); return;}
        String hyperlink=bookHyperlinkTextField.getText();
        if(title.isEmpty()||author.isEmpty()||id.isEmpty()||hyperlink.isEmpty()){validityLabel.setText("Specify the book correctly"); return; }
        else{
            if(Client.addBook(id,title,author,catgeory,hyperlink)) validityLabel.setText("Book added successfully");
            else validityLabel.setText("Already Book added with this ID");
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

    @FXML
    protected void onViewAllBooksButtonClick() throws IOException {
        Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Admin_view_all_books.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        Admin_view_all_books controller = fxmlLoader.getController();
        controller.loadBooks();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = new Stage();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("View All Books' Status");
        stage.setScene(scene);
        stage.show();
    }

}