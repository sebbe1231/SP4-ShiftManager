package dk.shiftmanager;

import dk.shiftmanager.database.TeamRepository;
import dk.shiftmanager.database.UserRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;

public class CompanyMenuController {

    @FXML
    private Label companyNameLabel;

    @FXML
    private ListView<String> teamList;

    @FXML
    private TextField teamNameField;

    @FXML
    private ListView<String> userList;

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private ComboBox<String> teamBox;

    @FXML
    private CheckBox managerCheckBox;

    @FXML
    private Label messageLabel;

    private Company company;

    public void showCompany(Company company) throws SQLException {
        this.company = company;
        companyNameLabel.setText(company.getName());

        teamList.getItems().addAll(TeamRepository.getTeamNames(company.getId()));
        teamBox.getItems().addAll(TeamRepository.getTeamNames(company.getId()));
        userList.getItems().addAll(TeamRepository.getTeamUsers(company.getId()));
    }

    @FXML
    private void handleCreateTeam() throws SQLException {
        String teamName = teamNameField.getText();

        if (teamName.isEmpty()) {
            messageLabel.setText("Write a team name first.");
            return;
        }

        TeamRepository.addTeam(teamName, company.getId());

        teamList.getItems().add(teamName);
        teamBox.getItems().add(teamName);
        teamNameField.clear();
        messageLabel.setText("Team " + teamName + " was created.");
    }

    @FXML
    private void handleAddUser() throws SQLException {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String team = teamBox.getValue();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || team == null) {
            messageLabel.setText("Fill in all fields and choose a team.");
            return;
        }

        // If the user already has an account, we use that account
        int userId = UserRepository.getUserId(email);
        if (userId == -1) {
            UserRepository.addUser(name, password, email);
            userId = UserRepository.getUserId(email);
        }

        int teamId = TeamRepository.getTeamId(team, company.getId());
        TeamRepository.addUserToTeam(userId, teamId, managerCheckBox.isSelected());

        String role = "Employee";
        if (managerCheckBox.isSelected()) {
            role = "Manager";
        }

        userList.getItems().add(name + " - " + email + " - " + team + " - " + role);
        nameField.clear();
        emailField.clear();
        passwordField.clear();
        managerCheckBox.setSelected(false);
        messageLabel.setText(name + " was added to " + team + ".");
    }

    @FXML
    private void handleRemoveUser() throws SQLException {
        String user = userList.getSelectionModel().getSelectedItem();

        if (user == null) {
            messageLabel.setText("Select a user to remove.");
            return;
        }

        // The text looks like this: "Anna Jensen - anna@mail.dk - Kitchen - Employee"
        String[] parts = user.split(" - ");
        String email = parts[1];
        String team = parts[2];

        int userId = UserRepository.getUserId(email);
        int teamId = TeamRepository.getTeamId(team, company.getId());
        TeamRepository.removeUserFromTeam(userId, teamId);

        userList.getItems().remove(user);
        messageLabel.setText("The user was removed from " + team + ".");
    }

    @FXML
    private void handleLogout() throws IOException {
        Parent root = FXMLLoader.load(ShiftManager.class.getResource("login-view.fxml"));
        companyNameLabel.getScene().setRoot(root);
    }
}
