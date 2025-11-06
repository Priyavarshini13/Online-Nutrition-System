package com.application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddMealController {

    @FXML
    private TextField mealNameField;

    @FXML
    private TextField caloriesField;

    @FXML
    private TextField proteinField;

    @FXML
    private TextField carbsField;

    @FXML
    private TextField fatField;

    // Save Meal Button Action
    @FXML
    private void saveMeal() {
        String mealName = mealNameField.getText();
        String calories = caloriesField.getText();
        String protein = proteinField.getText();
        String carbs = carbsField.getText();
        String fats = fatField.getText();

        if (mealName.isEmpty() || calories.isEmpty() || protein.isEmpty() || carbs.isEmpty() || fats.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill all fields.");
            return;
        }

        String query = "INSERT INTO meals (meal_name, calories, protein, carbs, fats) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, mealName);
            pst.setInt(2, Integer.parseInt(calories));
            pst.setFloat(3, Float.parseFloat(protein));
            pst.setFloat(4, Float.parseFloat(carbs));
            pst.setFloat(5, Float.parseFloat(fats));

            pst.executeUpdate();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Meal added successfully!");

            // Clear fields after saving
            mealNameField.clear();
            caloriesField.clear();
            proteinField.clear();
            carbsField.clear();
            fatField.clear();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to add meal.");
        }
    }

    // Go Back to Dashboard Button Action
    @FXML
    private void goBackToDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Dashboard.fxml")); // ✅ correct path
            Parent root = loader.load();
            Stage stage = (Stage) mealNameField.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Navigation Error", "Failed to load Dashboard.");
        }
    }

    // Helper method to show alerts
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
