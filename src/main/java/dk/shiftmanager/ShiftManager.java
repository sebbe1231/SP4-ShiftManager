package dk.shiftmanager;

import dk.shiftmanager.database.DBInitializer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class ShiftManager extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        try {
            DBInitializer.initialize();
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
        }

        // Load the login screen from login-view.fxml (edit it in Scene Builder)
        FXMLLoader loader = new FXMLLoader(ShiftManager.class.getResource("login-view.fxml"));

        // Scene
        Scene scene = new Scene(loader.load());

        // Stage
        stage.setTitle("Shift Manager");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
