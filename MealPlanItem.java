package com.application.models;

public class MealPlanItem {
    private String mealName;
    private double calories;
    private double protein;
    private double carbs;

    public MealPlanItem(String mealName, double calories, double protein, double carbs) {
        this.mealName = mealName;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
    }

    // Getters and Setters
    public String getMealName() {
        return mealName;
    }

    public void setMealName(String mealName) {
        this.mealName = mealName;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public double getProtein() {
        return protein;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public double getCarbs() {
        return carbs;
    }

    public void setCarbs(double carbs) {
        this.carbs = carbs;
    }

    @Override
    public String toString() {
        return mealName + " (" + calories + " kcal, " + protein + "g protein, " + carbs + "g carbs)";
    }
}
