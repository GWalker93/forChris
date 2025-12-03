package edu.utsa.cs3443.totalForChris;

public class DailySummary {
    private int totalCalories;
    private int totalProtein;
    private int totalCarbs;
    private int totalFat;

    public DailySummary(int totalCalories, int totalProtein, int totalCarbs, int totalFat) {
        this.totalCalories = totalCalories;
        this.totalProtein = totalProtein;
        this.totalCarbs = totalCarbs;
        this.totalFat = totalFat;
    }

    public int getTotalCalories() {
        return totalCalories;
    }

    public int getTotalProtein() {
        return totalProtein;
    }

    public int getTotalCarbs() {
        return totalCarbs;
    }

    public int getTotalFat() {
        return totalFat;
    }

    @Override
    public String toString() {
        return "Calories: " + totalCalories +
                " | Protein: " + totalProtein +
                "g | Carbs: " + totalCarbs +
                "g | Fat: " + totalFat + "g";
    }
}

