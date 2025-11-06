package com.application;

import java.util.ArrayList;
import java.util.List;

public class RecommendationEngine {

    public List<String> generateRecommendations(double avgCalories) {
        List<String> recommendations = new ArrayList<>();

        if (avgCalories < 1800) {
            recommendations.add("Your calorie intake seems low. Consider adding more whole grains, nuts, and healthy fats.");
            recommendations.add("Include calorie-dense foods like bananas, peanut butter, or milk.");
        } 
        else if (avgCalories >= 1800 && avgCalories <= 2200) {
            recommendations.add("Your calorie intake is balanced. Maintain your routine and focus on nutrient diversity.");
            recommendations.add("Add more fruits and green vegetables to enhance micronutrient intake.");
        } 
        else {
            recommendations.add("Your calorie intake is high. Try reducing processed foods and sugar-rich snacks.");
            recommendations.add("Focus on lean proteins and fiber-rich foods to stay full longer.");
        }

        // You can easily expand this logic later to include macros (protein, carbs, fat)
        recommendations.add("Stay hydrated and aim for 7–8 hours of sleep for optimal metabolism.");
        recommendations.add("Engage in at least 30 minutes of physical activity daily.");

        return recommendations;
    }
}
