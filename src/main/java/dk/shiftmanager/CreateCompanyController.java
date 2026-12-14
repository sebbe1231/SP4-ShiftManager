package dk.shiftmanager;

import dk.shiftmanager.database.CompanyRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;

public class CreateCompanyController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    private void handleCreateCompany() throws IOException, SQLException {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please fill in all fields.");
            return;
        }

        try {
            CompanyRepository.addCompany(name, password, email);
        } catch (SQLException e) {
            errorLabel.setText("That email is already used.");
            return;
        }

        FXMLLoader loader = new FXMLLoader(ShiftManager.class.getResource("company-menu-view.fxml"));
        Parent root = loader.load();
        CompanyMenuController menu = loader.getController();
        Company company = CompanyRepository.login(email, password);
        menu.showCompany(company);
        nameField.getScene().setRoot(root);
    }

    @FXML
    private void handleBack() throws IOException {
        Parent root = FXMLLoader.load(ShiftManager.class.getResource("login-view.fxml"));
        nameField.getScene().setRoot(root);
    }
}
