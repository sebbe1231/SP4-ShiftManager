package dk.shiftmanager;

import dk.shiftmanager.database.CompanyRepository;
import dk.shiftmanager.database.UserRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label userErrorLabel;

    @FXML
    private TextField companyEmailField;

    @FXML
    private PasswordField companyPasswordField;

    @FXML
    private Label companyErrorLabel;

    @FXML
    private void handleLogin() throws IOException, SQLException {
        String email = emailField.getText();
        String password = passwordField.getText();

        User user = UserRepository.login(email, password);

        if (user == null) {
            userErrorLabel.setText("Wrong email or password.");
            return;
        }

        FXMLLoader loader = new FXMLLoader(ShiftManager.class.getResource("timesheet-view.fxml"));
        Parent root = loader.load();
        TimesheetController timesheet = loader.getController();
        timesheet.showUser(user.getName());
        emailField.getScene().setRoot(root);
    }

    @FXML
    private void handleCompanyLogin() throws IOException, SQLException {
        String email = companyEmailField.getText();
        String password = companyPasswordField.getText();

        Company company = CompanyRepository.login(email, password);

        if (company == null) {
            companyErrorLabel.setText("Wrong email or password.");
            return;
        }

        FXMLLoader loader = new FXMLLoader(ShiftManager.class.getResource("company-menu-view.fxml"));
        Parent root = loader.load();
        CompanyMenuController menu = loader.getController();
        menu.showCompany(company);
        companyEmailField.getScene().setRoot(root);
    }

    @FXML
    private void onCreateCompanyClicked() throws IOException {
        Parent root = FXMLLoader.load(ShiftManager.class.getResource("create-company-view.fxml"));
        companyEmailField.getScene().setRoot(root);
    }
}
