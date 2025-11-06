package com.application;

import javafx.beans.property.*;

public class Meal {
    private final IntegerProperty id;
    private final StringProperty mealName;
    private final IntegerProperty calories;
    private final FloatProperty protein;
    private final FloatProperty carbs;
    private final FloatProperty fats;

    public Meal(int id, String mealName, int calories, float protein, float carbs, float fats) {
        this.id = new SimpleIntegerProperty(id);
        this.mealName = new SimpleStringProperty(mealName);
        this.calories = new SimpleIntegerProperty(calories);
        this.protein = new SimpleFloatProperty(protein);
        this.carbs = new SimpleFloatProperty(carbs);
        this.fats = new SimpleFloatProperty(fats);
    }

    // Getters
    public int getId() { return id.get(); }
    public String getMealName() { return mealName.get(); }
    public int getCalories() { return calories.get(); }
    public float getProtein() { return protein.get(); }
    public float getCarbs() { return carbs.get(); }
    public float getFats() { return fats.get(); }

    // Property getters (needed for TableView binding)
    public IntegerProperty idProperty() { return id; }
    public StringProperty mealNameProperty() { return mealName; }
    public IntegerProperty caloriesProperty() { return calories; }
    public FloatProperty proteinProperty() { return protein; }
    public FloatProperty carbsProperty() { return carbs; }
    public FloatProperty fatsProperty() { return fats; }
}
