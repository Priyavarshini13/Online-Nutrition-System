package com.application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import java.util.Map;
import java.util.TreeMap;
import java.util.List;

public class ProgressController {

    @FXML
    private LineChart<String, Number> progressChart;

    @FXML
    private Label summaryLabel;

    private final Map<String, Double> weeklyCalories = new TreeMap<>();

    @FXML
    private void initialize() {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Weekly Calorie Progress");

        weeklyCalories.put("Mon", 1800.0);
        weeklyCalories.put("Tue", 2000.0);
        weeklyCalories.put("Wed", 1750.0);
        weeklyCalories.put("Thu", 2100.0);
        weeklyCalories.put("Fri", 1900.0);
        weeklyCalories.put("Sat", 2300.0);
        weeklyCalories.put("Sun", 2000.0);

        for (var entry : weeklyCalories.entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }

        progressChart.getData().add(series);

        double avgCalories = calcAverageCalories();

        // ✅ Recommendation logic
        RecommendationEngine engine = new RecommendationEngine();
        List<String> tips = engine.generateRecommendations(avgCalories);

        // Display the average and recommendations
        String recommendationsText = String.join("\n• ", tips);
        summaryLabel.setText(
            "Average weekly intake: " + avgCalories + " kcal\n\nRecommendations:\n• " + recommendationsText
        );
    }

    private double calcAverageCalories() {
        return weeklyCalories.values().stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    // ✅ Navigation back to Dashboard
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
}
