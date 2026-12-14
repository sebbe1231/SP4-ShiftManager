package dk.shiftmanager;

import dk.shiftmanager.database.DBInitializer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;

public class ShiftManager extends Application {

    @Override
    public void start(Stage stage) {

        try {
            DBInitializer.initialize();
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
        }
        // Title
        Label title = new Label("Shift Manager");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");

        Label subtitle = new Label("Sign in to your account");

        // Input fields
        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        // Login button
        Button loginButton = new Button("Login");
        loginButton.setMaxWidth(Double.MAX_VALUE);

        // Login button action
        loginButton.setOnAction(event -> {
            String email = emailField.getText();
            String password = passwordField.getText();

            System.out.println("Email: " + email);
            System.out.println("Password entered");
        });

        // Layout
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setMaxWidth(350);

        layout.getChildren().addAll(
                title,
                subtitle,
                emailField,
                passwordField,
                loginButton
        );

        // Scene
        Scene scene = new Scene(layout, 800, 600);

        // Stage
        stage.setTitle("Shift Manager");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}