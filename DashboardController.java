package com.application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private void openAddMeal(ActionEvent event) {
        navigateTo("/AddMeal.fxml", "Add New Meal", event);
    }

    @FXML
    private void openViewMeals(ActionEvent event) {
        navigateTo("/ViewMeals.fxml", "View Meals", event);
    }

    @FXML
    private void openFoodLog(ActionEvent event) {
        navigateTo("/FoodLog.fxml", "Food Log Tracker", event);
    }

    @FXML
    private void openProgress(ActionEvent event) {
        navigateTo("/Progress.fxml", "Progress Tracker", event);
    }

    @FXML
    private void openMealPlan(ActionEvent event) {
        navigateTo("/MealPlan.fxml", "Meal Plan", event);
    }

    @FXML
    private void logout(ActionEvent event) {
        navigateTo("/Login.fxml", "Login", event);
    }

    /** ✅ Common navigation method **/
    private void navigateTo(String fxmlFile, String title, ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Online Nutrition System – " + title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
