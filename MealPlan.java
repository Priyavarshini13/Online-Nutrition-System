package com.application.models;

import java.util.ArrayList;
import java.util.List;

public class MealPlan {
    private String planName;
    private List<MealPlanItem> items;

    public MealPlan(String planName) {
        this.planName = planName;
        this.items = new ArrayList<>();
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public List<MealPlanItem> getItems() {
        return items;
    }

    public void addItem(MealPlanItem item) {
        items.add(item);
    }

    public void removeItem(MealPlanItem item) {
        items.remove(item);
    }

    // ✅ Replaced streams with simple loops for compatibility
    public double getTotalCalories() {
        double total = 0;
        for (MealPlanItem item : items) {
            total += item.getCalories();
        }
        return total;
    }

    public double getTotalProtein() {
        double total = 0;
        for (MealPlanItem item : items) {
            total += item.getProtein();
        }
        return total;
    }

    public double getTotalCarbs() {
        double total = 0;
        for (MealPlanItem item : items) {
            total += item.getCarbs();
        }
        return total;
    }

    @Override
    public String toString() {
        return planName + " - " + items.size() + " items (" + getTotalCalories() + " kcal)";
    }
}
