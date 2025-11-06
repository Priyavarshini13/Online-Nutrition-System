package com.application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewMealsController {

    @FXML
    private TableView<Meal> mealTable;

    @FXML
    private TableColumn<Meal, String> mealNameColumn;

    @FXML
    private TableColumn<Meal, Integer> caloriesColumn;

    @FXML
    private TableColumn<Meal, Float> proteinColumn;

    @FXML
    private TableColumn<Meal, Float> carbsColumn;

    @FXML
    private TableColumn<Meal, Float> fatsColumn;

    private final ObservableList<Meal> mealList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Set up column bindings
        mealNameColumn.setCellValueFactory(new PropertyValueFactory<>("mealName"));
        caloriesColumn.setCellValueFactory(new PropertyValueFactory<>("calories"));
        proteinColumn.setCellValueFactory(new PropertyValueFactory<>("protein"));
        carbsColumn.setCellValueFactory(new PropertyValueFactory<>("carbs"));
        fatsColumn.setCellValueFactory(new PropertyValueFactory<>("fats"));

        loadMealsFromDatabase();
    }

    private void loadMealsFromDatabase() {
        String query = "SELECT id, meal_name, calories, protein, carbs, fats FROM meals";

        try (Connection conn = Database.getConnection();
             PreparedStatement pst = conn.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            mealList.clear();

            while (rs.next()) {
                Meal meal = new Meal(
                        rs.getInt("id"),
                        rs.getString("meal_name"),
                        rs.getInt("calories"),
                        rs.getFloat("protein"),
                        rs.getFloat("carbs"),
                        rs.getFloat("fats")
                );
                mealList.add(meal);
            }

            mealTable.setItems(mealList);

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Database Error", "Unable to load meals from database.");
        }
    }

    @FXML
    private void goBack() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/Dashboard.fxml"));
            Stage stage = (Stage) mealTable.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Navigation Error", "Failed to return to Dashboard.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
