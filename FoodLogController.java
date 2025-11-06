package com.application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.application.models.FoodLog;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FoodLogController {

    @FXML private DatePicker datePicker;
    @FXML private TextField mealNameField;
    @FXML private TextField caloriesField;
    @FXML private TextField proteinField;
    @FXML private TextField carbsField;
    @FXML private TextField fatsField;
    @FXML private VBox logListContainer;
    @FXML private Label totalCaloriesLabel;

    private final List<FoodLog> foodLogs = new ArrayList<>();

    @FXML
    public void initialize() {
        if (datePicker != null) {
            datePicker.setValue(LocalDate.now());
        }
        if (totalCaloriesLabel != null) {
            totalCaloriesLabel.setText("Total Calories: 0 kcal");
        }
    }

    @FXML
    private void addFoodLog() {
        try {
            String mealName = mealNameField.getText();
            if (mealName == null || mealName.trim().isEmpty()) {
                showAlert("Input Error", "Meal name cannot be empty!");
                return;
            }

            double calories = parseDoubleSafe(caloriesField.getText());
            double protein = parseDoubleSafe(proteinField.getText());
            double carbs = parseDoubleSafe(carbsField.getText());
            double fats = parseDoubleSafe(fatsField.getText());

            LocalDate date = (datePicker != null && datePicker.getValue() != null)
                    ? datePicker.getValue()
                    : LocalDate.now();

            FoodLog log = new FoodLog(date, mealName.trim(), calories, protein, carbs, fats);
            foodLogs.add(log);

            displayLogs();
            clearFields();
        } catch (Exception e) {
            showAlert("Error", "Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void displayLogs() {
        if (logListContainer == null || totalCaloriesLabel == null) return;

        logListContainer.getChildren().clear();
        double totalCalories = 0;

        for (FoodLog log : foodLogs) {
            String displayText = String.format(
                    "%s | %s | %.1f kcal | P: %.1f | C: %.1f | F: %.1f",
                    log.getDate(), log.getMealName(), log.getCalories(),
                    log.getProtein(), log.getCarbs(), log.getFats()
            );
            Label label = new Label(displayText);
            label.setStyle("-fx-padding: 4; -fx-font-size: 13;");
            logListContainer.getChildren().add(label);
            totalCalories += log.getCalories();
        }

        totalCaloriesLabel.setText("Total Calories: " + totalCalories + " kcal");
    }

    @FXML
    private void goBackToDashboard(ActionEvent event) {
        try {
            // Adjust the resource path to match your project structure.
            // In your project you previously used "/Dashboard.fxml", so we'll use that.
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Dashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Online Nutrition System - Dashboard");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Navigation Error", "Unable to load the dashboard screen.");
        }
    }

    private void clearFields() {
        if (mealNameField != null) mealNameField.clear();
        if (caloriesField != null) caloriesField.clear();
        if (proteinField != null) proteinField.clear();
        if (carbsField != null) carbsField.clear();
        if (fatsField != null) fatsField.clear();
    }

    private double parseDoubleSafe(String value) {
        try {
            return (value == null || value.trim().isEmpty()) ? 0 : Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
