package com.application.models;

import java.time.LocalDate;

public class FoodLog {
    private LocalDate date;
    private String mealName;
    private double calories;
    private double protein;
    private double carbs;
    private double fats;

    public FoodLog(LocalDate date, String mealName, double calories, double protein, double carbs, double fats) {
        this.date = date;
        this.mealName = mealName;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
    }

    public LocalDate getDate() { return date; }
    public String getMealName() { return mealName; }
    public double getCalories() { return calories; }
    public double getProtein() { return protein; }
    public double getCarbs() { return carbs; }
    public double getFats() { return fats; }
}
