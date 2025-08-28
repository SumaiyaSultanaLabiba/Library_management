package com.example.library_management;


import FileHandling.UserRequestFile;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import process.UserRequest;

import java.io.IOException;
import java.util.List;

public class Admin_dashboard {
    @FXML
    private Label dashboardLabel;
    @FXML
    private Button addBookButton;
    @FXML
    private Button removeBookButton;
    @FXML
    private Button addUserButton;
    @FXML
    private Button viewAllBooksButton;
    @FXML
    private Button viewIssuedBooksButton;
    @FXML
    private Button logoutButton;
    @FXML
    private AnchorPane root;
    @FXML
    private Label welcomeLabel;
    public static String adminName;


    public void initialize()
    {
        welcomeLabel.setText("Welcome back "+adminName+"!");
        List<UserRequest> requests = UserRequestFile.getAllRequests();
        Node notificationNode = createNotificationBell(requests);
        root.getChildren().add(notificationNode);
        AnchorPane.setTopAnchor(notificationNode, 150.0);
        AnchorPane.setLeftAnchor(notificationNode, 1000.0);
    }



    public Node createNotificationBell(List<UserRequest> requests) {

        ImageView bellIcon = new ImageView(new Image("bell.jpg"));
        bellIcon.setFitHeight(100);
        bellIcon.setFitWidth(100);

        Label badge = new Label(String.valueOf(requests.size()));
        badge.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-size: 20px;"
                + "-fx-min-height: 50; -fx-min-width: 50; -fx-max-height: 50; -fx-max-width: 50;" +
                "-fx-background-radius: 50%; -fx-alignment: center;");
        badge.setVisible(requests.size() > 0);

        StackPane bellStack = new StackPane(bellIcon, badge);
        StackPane.setAlignment(badge, Pos.TOP_RIGHT);

        VBox dropdown = new VBox();
        dropdown.setStyle("-fx-background-color: white; -fx-border-color: black;" + "-fx-effect: dropshadow(two-pass-box, gray, 5, 0, 0, 1);");
        dropdown.setSpacing(10);
        dropdown.setVisible(false);

        for (UserRequest item : requests) {
            String name = item.getName();
            String password = item.getPassword();
            Label entry = new Label("Joining Request: Name:"+name + ", Password:" + password);
            entry.setStyle("-fx-background-color: #f7f7f7; -fx-padding: 4 8 4 8;");
            entry.setWrapText(true);
            entry.setMaxWidth(300);
            dropdown.getChildren().add(entry);
        }

        bellStack.setOnMouseClicked(e -> {
            dropdown.setVisible(!dropdown.isVisible());
        });

        StackPane notificationContainer = new StackPane();

        HBox bellAndDropdown = new HBox();
        bellAndDropdown.setSpacing(5); // Space between bell and dropdown
        bellAndDropdown.setAlignment(Pos.CENTER_LEFT);
        bellAndDropdown.getChildren().addAll(bellStack, dropdown);

        notificationContainer.getChildren().add(bellAndDropdown);
        notificationContainer.setAlignment(Pos.TOP_RIGHT);

        return notificationContainer;
    }


    @FXML
    protected void onAddBookButtonClick() throws IOException {
        Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Admin_add_book.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = new Stage();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("Book Specification for Adding to the Library");
        stage.setScene(scene);
        stage.show();
    }


    @FXML
    protected void onRemoveBookButtonClick() throws IOException {
        Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Admin_remove_book.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = new Stage();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("Book Specification for removing from the Library");
        stage.setScene(scene);
        stage.show();
    }


    @FXML
    protected void onAddUserButtonClick() throws IOException {
        Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Admin_add_user.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = new Stage();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("User information for register as a new member");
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


    @FXML
    protected void onViewIssuedBooksButtonClick() throws IOException {
        Image backgroundImage = new Image(getClass().getResourceAsStream("/library.jpg"));

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1500, 750, true, true, true, false)
        );

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Admin_view_issued_books.fxml"));
        Parent fxmlContent = fxmlLoader.load();

        Admin_view_issued_books controller = fxmlLoader.getController();
        controller.loadIssuedBooks();

        StackPane root = new StackPane();
        root.setBackground(new Background(background));
        root.getChildren().add(fxmlContent);

        Stage stage = new Stage();
        Scene scene = new Scene(root, 1500, 750);
        stage.setTitle("View issued books status");
        stage.setScene(scene);
        stage.show();
    }


    @FXML
    protected void onLogoutButtonClick() throws IOException {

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