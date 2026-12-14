package dk.shiftmanager;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class TimesheetController {

    @FXML
    private ComboBox<String> teamBox;

    @FXML
    private Label userNameLabel;

    @FXML
    private Label weekLabel;

    @FXML
    private VBox mondayBox;

    @FXML
    private VBox tuesdayBox;

    @FXML
    private VBox wednesdayBox;

    @FXML
    private VBox thursdayBox;

    @FXML
    private VBox fridayBox;

    @FXML
    private VBox saturdayBox;

    @FXML
    private VBox sundayBox;

    @FXML
    private Label selectedLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private ListView<String> requestList;

    private String userName;
    private int week = 51;

    // The shift the user clicked on
    private String selectedShift;
    private String selectedEmployee;

    public void showUser(String name) {
        userName = name;
        userNameLabel.setText(name);

        teamBox.getItems().add("Kitchen");
        teamBox.getItems().add("Cashiers");
        teamBox.setValue("Kitchen");

        showWeek();
    }

    @FXML
    private void handleTeamChanged() {
        showWeek();
    }

    @FXML
    private void handlePreviousWeek() {
        week = week - 1;
        showWeek();
    }

    @FXML
    private void handleNextWeek() {
        week = week + 1;
        showWeek();
    }

    @FXML
    private void handleLogout() throws IOException {
        Parent root = FXMLLoader.load(ShiftManager.class.getResource("login-view.fxml"));
        weekLabel.getScene().setRoot(root);
    }

    @FXML
    private void handleRequestShift() {
        if (selectedShift == null) {
            messageLabel.setText("Click on a shift first.");
            return;
        }

        if (selectedEmployee != null) {
            messageLabel.setText("You can only request open shifts.");
            return;
        }

        String request = "Take shift: " + selectedShift + " (week " + week + ") - Pending";

        if (requestList.getItems().contains(request)) {
            messageLabel.setText("You have already requested this shift.");
            return;
        }

        requestList.getItems().add(request);
        messageLabel.setText("Your request was sent to the manager.");
    }

    @FXML
    private void handleSickDay() {
        if (selectedShift == null) {
            messageLabel.setText("Click on a shift first.");
            return;
        }

        if (selectedEmployee == null || !selectedEmployee.equals(userName)) {
            messageLabel.setText("You can only report sick on your own shifts.");
            return;
        }

        String request = "Sick day: " + selectedShift + " (week " + week + ") - Pending";

        if (requestList.getItems().contains(request)) {
            messageLabel.setText("You have already reported sick on this shift.");
            return;
        }

        requestList.getItems().add(request);
        messageLabel.setText("Your sick day was sent to the manager.");
    }

    @FXML
    private void handleCancelRequest() {
        String request = requestList.getSelectionModel().getSelectedItem();

        if (request == null) {
            messageLabel.setText("Select a request to cancel.");
            return;
        }

        requestList.getItems().remove(request);
        messageLabel.setText("The request was cancelled.");
    }

    private void showWeek() {
        weekLabel.setText("Week " + week);

        selectedShift = null;
        selectedEmployee = null;
        selectedLabel.setText("Click on a shift to see more.");

        mondayBox.getChildren().clear();
        tuesdayBox.getChildren().clear();
        wednesdayBox.getChildren().clear();
        thursdayBox.getChildren().clear();
        fridayBox.getChildren().clear();
        saturdayBox.getChildren().clear();
        sundayBox.getChildren().clear();

        // Example shifts. These should come from the database later.
        addShift(mondayBox, "Monday", "08:00-16:00 Meat", userName, 8);
        addShift(mondayBox, "Monday", "16:00-22:00 Meat", "Bo Hansen", 6);
        addShift(tuesdayBox, "Tuesday", "08:00-16:00 Vegetables", "Bo Hansen", 8);
        addShift(wednesdayBox, "Wednesday", "08:00-16:00 Cleaning", userName, 8);
        addShift(thursdayBox, "Thursday", "16:00-22:00 Meat", null, 6);
        addShift(fridayBox, "Friday", "08:00-16:00 Vegetables", userName, 8);
        addShift(fridayBox, "Friday", "22:00-06:00 Cleaning", null, 8);
        addShift(saturdayBox, "Saturday", "08:00-16:00 Meat", "Bo Hansen", 8);
        addShift(sundayBox, "Sunday", "16:00-22:00 Vegetables", null, 6);
    }

    private void addShift(VBox day, String dayName, String time, String employee, int hours) {
        Label shift = new Label();
        shift.setMaxWidth(Double.MAX_VALUE);
        shift.setWrapText(true);

        if (employee == null) {
            shift.setText(time + "\nOPEN");
            shift.setStyle("-fx-background-color: khaki; -fx-padding: 4;");
        } else if (employee.equals(userName)) {
            shift.setText(time + "\n" + employee);
            shift.setStyle("-fx-background-color: lightgreen; -fx-padding: 4;");
        } else {
            shift.setText(time + "\n" + employee);
            shift.setStyle("-fx-background-color: lightgray; -fx-padding: 4;");
        }

        shift.setOnMouseClicked(event -> selectShift(dayName, time, employee, hours));

        day.getChildren().add(shift);
    }

    private void selectShift(String dayName, String time, String employee, int hours) {
        selectedShift = dayName + " " + time;
        selectedEmployee = employee;

        // 150 kr per hour, and 1.5 times more in the weekend
        double pay = hours * 150;
        if (dayName.equals("Saturday") || dayName.equals("Sunday")) {
            pay = pay * 1.5;
        }

        String who = employee;
        if (employee == null) {
            who = "OPEN";
        }

        selectedLabel.setText(selectedShift + "  |  " + hours + " hours  |  " + pay + " kr  |  " + who);
        messageLabel.setText("");
    }
}
