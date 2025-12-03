package edu.utsa.cs3443.totalForChris;

import java.time.LocalDate;

public class FoodEntry {
    private String userEmail;
    private String name;
    private int calories;
    private int protein;
    private int carbs;
    private int fat;
    private LocalDate date;

    public FoodEntry(String userEmail, String name, int calories,
                     int protein, int carbs, int fat, LocalDate date) {
        this.userEmail = userEmail;
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.date = date;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getName() {
        return name;
    }

    public int getCalories() {
        return calories;
    }

    public int getProtein() {
        return protein;
    }

    public int getCarbs() {
        return carbs;
    }

    public int getFat() {
        return fat;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return date + " - " + name + " (" + calories + " kcal, "
                + protein + "P/" + carbs + "C/" + fat + "F)";
    }
}
