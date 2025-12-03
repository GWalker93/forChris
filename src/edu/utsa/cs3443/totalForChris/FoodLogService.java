package edu.utsa.cs3443.totalForChris;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class FoodLogService {

    private final FoodEntryRepository foodRepo;

    public FoodLogService(FoodEntryRepository foodRepo) {
        this.foodRepo = foodRepo;
    }

    public void addEntry(User user, String foodName, int calories,
                         int protein, int carbs, int fat, LocalDate date) {
        FoodEntry entry = new FoodEntry(user.getEmail(), foodName, calories, protein, carbs, fat, date);
        foodRepo.addEntry(entry);
    }

    public DailySummary getDailySummary(User user, LocalDate date) {
        List<FoodEntry> entries = foodRepo.getEntriesForUserOnDate(user.getEmail(), date);
        int c = 0, p = 0, carb = 0, f = 0;
        for (FoodEntry e : entries) {
            c += e.getCalories();
            p += e.getProtein();
            carb += e.getCarbs();
            f += e.getFat();
        }
        return new DailySummary(c, p, carb, f);
    }

    public int getWeeklyTotalCalories(User user, LocalDate endDate) {
        LocalDate startDate = endDate.minus(6, ChronoUnit.DAYS);
        List<FoodEntry> entries = foodRepo.getEntriesForUserInRange(user.getEmail(), startDate, endDate);

        int total = 0;
        for (FoodEntry e : entries) {
            total += e.getCalories();
        }
        return total;
    }
}

