package com.application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class MealPlanController {

    @FXML
    private ComboBox<String> mealTypeCombo;

    @FXML
    private TableView<FoodItem> mealTable;

    @FXML
    private TableColumn<FoodItem, String> nameColumn;

    @FXML
    private TableColumn<FoodItem, Double> caloriesColumn;

    @FXML
    private Label totalCaloriesLabel;

    private final ObservableList<FoodItem> mealData = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Initialize combo box
        mealTypeCombo.setItems(FXCollections.observableArrayList("Breakfast", "Lunch", "Dinner"));
        mealTypeCombo.setValue("Breakfast");

        // Configure table columns
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        caloriesColumn.setCellValueFactory(new PropertyValueFactory<>("calories"));

        // Bind table with data
        mealTable.setItems(mealData);

        // Load default data
        loadMealData("Breakfast");

        // Update meal data when combo selection changes
        mealTypeCombo.setOnAction(event -> loadMealData(mealTypeCombo.getValue()));
    }

    // ✅ Called when user selects or clicks "Generate Meal Plan"
    @FXML
    private void generateMealPlan() {
        String selectedMeal = mealTypeCombo.getValue();
        loadMealData(selectedMeal);
    }

    // ✅ Back button navigation
    @FXML
  
    private void goBackToDashboard(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/Dashboard.fxml"));
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Online Nutrition System – Dashboard");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void loadMealData(String mealType) {
        mealData.clear();
        switch (mealType) {
            case "Breakfast" -> mealData.addAll(
                    new FoodItem("Oats", 150),
                    new FoodItem("Banana", 100),
                    new FoodItem("Milk", 120)
            );
            case "Lunch" -> mealData.addAll(
                    new FoodItem("Rice", 200),
                    new FoodItem("Dal", 180),
                    new FoodItem("Curd", 90)
            );
            case "Dinner" -> mealData.addAll(
                    new FoodItem("Chapati", 150),
                    new FoodItem("Paneer", 200),
                    new FoodItem("Soup", 80)
            );
        }

        // Update total calories label
        double total = mealData.stream().mapToDouble(FoodItem::getCalories).sum();
        totalCaloriesLabel.setText("Total: " + total + " kcal");
    }
}
