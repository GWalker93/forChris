package edu.utsa.cs3443.totalForChris;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FoodEntryRepository {

    private static final String FOOD_FILE = "data/food_entries.csv";

    private List<FoodEntry> entries = new ArrayList<>();

    public FoodEntryRepository() {
        load();
    }

    public void addEntry(FoodEntry entry) {
        entries.add(entry);
        save();
    }

    public List<FoodEntry> getEntriesForUserOnDate(String email, LocalDate date) {
        List<FoodEntry> result = new ArrayList<>();
        for (FoodEntry e : entries) {
            if (e.getUserEmail().equalsIgnoreCase(email) && e.getDate().equals(date)) {
                result.add(e);
            }
        }
        return result;
    }

    public List<FoodEntry> getEntriesForUserInRange(String email, LocalDate startDate, LocalDate endDate) {
        List<FoodEntry> result = new ArrayList<>();
        for (FoodEntry e : entries) {
            if (e.getUserEmail().equalsIgnoreCase(email) &&
                    ( !e.getDate().isBefore(startDate) && !e.getDate().isAfter(endDate))) {
                result.add(e);
            }
        }
        return result;
    }

    private void load() {
        entries.clear();
        File file = new File(FOOD_FILE);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); // header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 7) continue;

                String email = parts[0].trim();
                String name = parts[1].trim();
                int calories = Integer.parseInt(parts[2].trim());
                int protein = Integer.parseInt(parts[3].trim());
                int carbs = Integer.parseInt(parts[4].trim());
                int fat = Integer.parseInt(parts[5].trim());
                LocalDate date = LocalDate.parse(parts[6].trim());

                FoodEntry entry = new FoodEntry(email, name, calories, protein, carbs, fat, date);
                entries.add(entry);
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading food_entries.csv entries: " + e.getMessage());
        }
    }

    private void save() {
        File file = new File(FOOD_FILE);
        file.getParentFile().mkdirs();

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("email,name,calories,protein,carbs,fat,date");
            for (FoodEntry e : entries) {
                pw.printf("%s,%s,%d,%d,%d,%d,%s%n",
                        e.getUserEmail(),
                        e.getName(),
                        e.getCalories(),
                        e.getProtein(),
                        e.getCarbs(),
                        e.getFat(),
                        e.getDate().toString()
                );
            }
        } catch (IOException e) {
            System.err.println("Error saving food_entries.csv entries: " + e.getMessage());
        }
    }
}
