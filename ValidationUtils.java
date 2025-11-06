package com.application;

public class ValidationUtils {

    public static boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) return false;
        return str.matches("\\d+(\\.\\d+)?");
    }

    public static boolean isNonEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }

    public static boolean validateMealInput(String mealName, String calories, String protein, String carbs, String fats) {
        return isNonEmpty(mealName)
                && isNumeric(calories)
                && isNumeric(protein)
                && isNumeric(carbs)
                && isNumeric(fats);
    }
}
