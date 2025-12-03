package edu.utsa.cs3443.totalForChris;

import java.time.LocalDate;
import java.util.Scanner;

public class FoodiesConsoleApp {

    private final AuthService authService;
    private final FoodLogService logService;
    private User currentUser; // logged-in user
    private final Scanner scanner = new Scanner(System.in);

    public FoodiesConsoleApp() {
        UserRepository userRepo = new UserRepository();
        FoodEntryRepository foodRepo = new FoodEntryRepository();
        this.authService = new AuthService(userRepo);
        this.logService = new FoodLogService(foodRepo);
    }

    public static void main(String[] args) {
        FoodiesConsoleApp app = new FoodiesConsoleApp();
        app.run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            if (currentUser == null) {
                running = showWelcomeMenu();
            } else {
                showUserMenu();
            }
        }
        System.out.println("Goodbye!");
    }

    private boolean showWelcomeMenu() {
        System.out.println("=== Welcome to Foodies ===");
        System.out.println("1. Log In");
        System.out.println("2. Create Account");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                handleLogin();
                break;
            case "2":
                handleCreateAccount();
                break;
            case "3":
                return false;
            default:
                System.out.println("Invalid choice. Try again.");
        }
        return true;
    }

    private void handleLogin() {
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        User user = authService.login(email, password);
        if (user == null) {
            System.out.println("Login failed. Check your email or password.");
        } else {
            currentUser = user;
            System.out.println("Welcome back, " + currentUser.getName() + "!");
        }
    }

    private void handleCreateAccount() {
        System.out.println("=== Create Account ===");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Current weight (lbs): ");
        double currentWeight = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Goal weight (lbs): ");
        double goalWeight = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Daily calorie goal: ");
        int calGoal = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Protein goal (g): ");
        int proteinGoal = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Carb goal (g): ");
        int carbGoal = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Fat goal (g): ");
        int fatGoal = Integer.parseInt(scanner.nextLine().trim());

        User user = authService.register(name, email, password, age, currentWeight,
                goalWeight, calGoal, proteinGoal, carbGoal, fatGoal);
        if (user != null) {
            System.out.println("Account created. You can now log in.");
        }
    }

    private void showUserMenu() {
        System.out.println("\n=== Foodies Dashboard ===");
        System.out.println("Logged in as: " + currentUser.getName() +
                " | Daily goal: " + currentUser.getDailyCalorieGoal() + " kcal");
        System.out.println("1. Add Meal");
        System.out.println("2. View Today's Summary");
        System.out.println("3. View Weekly Summary");
        System.out.println("4. Update Goals");
        System.out.println("5. Log Out");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                handleAddMeal();
                break;
            case "2":
                handleViewToday();
                break;
            case "3":
                handleViewWeekly();
                break;
            case "4":
                handleUpdateGoals();
                break;
            case "5":
                currentUser = null;
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void handleAddMeal() {
        System.out.println("=== Add Meal ===");
        System.out.print("Food name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Calories: ");
        int calories = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Protein (g): ");
        int protein = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Carbs (g): ");
        int carbs = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Fat (g): ");
        int fat = Integer.parseInt(scanner.nextLine().trim());

        LocalDate today = LocalDate.now();
        logService.addEntry(currentUser, name, calories, protein, carbs, fat, today);
        System.out.println("Meal added for " + today + ".");
    }

    private void handleViewToday() {
        LocalDate today = LocalDate.now();
        DailySummary summary = logService.getDailySummary(currentUser, today);

        System.out.println("=== Today's Summary (" + today + ") ===");
        System.out.println(summary);
        int remaining = currentUser.getDailyCalorieGoal() - summary.getTotalCalories();
        System.out.println("Remaining calories: " + remaining + " kcal");
    }

    private void handleViewWeekly() {
        LocalDate today = LocalDate.now();
        int total = logService.getWeeklyTotalCalories(currentUser, today);
        double avg = total / 7.0;

        System.out.println("=== Weekly Summary (last 7 days, ending " + today + ") ===");
        System.out.println("Total calories: " + total);
        System.out.printf("Average per day: %.1f kcal%n", avg);
    }

    private void handleUpdateGoals() {
        System.out.println("=== Update Goals ===");

        System.out.print("New daily calorie goal (" + currentUser.getDailyCalorieGoal() + "): ");
        String calInput = scanner.nextLine().trim();
        if (!calInput.isEmpty()) {
            currentUser.setDailyCalorieGoal(Integer.parseInt(calInput));
        }

        System.out.print("New protein goal (" + currentUser.getProteinGoal() + "): ");
        String pInput = scanner.nextLine().trim();
        if (!pInput.isEmpty()) {
            currentUser.setProteinGoal(Integer.parseInt(pInput));
        }

        System.out.print("New carb goal (" + currentUser.getCarbGoal() + "): ");
        String cInput = scanner.nextLine().trim();
        if (!cInput.isEmpty()) {
            currentUser.setCarbGoal(Integer.parseInt(cInput));
        }

        System.out.print("New fat goal (" + currentUser.getFatGoal() + "): ");
        String fInput = scanner.nextLine().trim();
        if (!fInput.isEmpty()) {
            currentUser.setFatGoal(Integer.parseInt(fInput));
        }

        System.out.println("Goals updated (in memory).");
        // Note: if you want these goal changes persisted immediately,
        // you can add a userRepo.save() method and call it via AuthService.
    }
}

