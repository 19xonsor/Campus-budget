import javax.swing.JOptionPane;

// developer: Amr Elkheir
// logic developer: Kenneth Fosuhene

/*
 -Main driver class for the Campus Budget & Calorie Meal Planner.
 -Controls overall program flow and user interaction using JOptionPane.
 */ // commented by Amr Elkheir

public class main {

    /*
     -Entry point of the program.
     -Initializes user input (budget and gender),
     -creates the Tracker object, runs the main menu loop, and displays the final summary.
     */ //commented by Amr Elkheir
    public static void main(String[] args) {
        displayWelcome();

        double budget = readDouble("Enter your daily meal budget (ex 0.01, 15.50, no $):", 0.01, 10_000);
        Gender gender = getGender();
        int calorieGoal = gender.getCalorieGoal();

        Tracker tracker = new Tracker(budget, calorieGoal, gender);

        mealSelectionLoop(tracker);

        finalSummary(tracker);
    }

    
     // Displays the welcome message and program title. 
     //commented by Amr Elkheir
     
    private static void displayWelcome() {
        showMessage("--- Campus Budget & Calorie Meal Planner ---\nTrack your budget and calories while choosing meals.");
    }

    /* it Prompts the user to select a gender and also returns a Gender enum value used to determine calorie goals. */ 
    // commented by Ryan do
    private static Gender getGender() {
        String[] options = {"Female (2000 calories)", "Male (2500 calories)"};

        int choice = JOptionPane.showOptionDialog(
                null,
                "Select your gender:",
                "Gender Selection",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == JOptionPane.CLOSED_OPTION) exitProgram();
        return (choice == 0) ? Gender.WOMAN : Gender.MAN;
    }

    /*
     Main interactive menu loop, Displays current budget and calorie status, and processes user choices until the day ends.
     */ //commented by Amr ELkheir
    private static void mealSelectionLoop(Tracker tracker) {
        boolean running = true;

        while (running) {
            String menu =
                    "Remaining budget: $" + String.format("%.2f", tracker.getRemainingBudget()) + "\n" +
                    "Total calories so far: " + tracker.getTotalCalories() + "\n" +
                    "Calorie goal (" + tracker.getGenderLabel() + "): " + tracker.getCalorieGoal() + "\n\n" +
                    "Choose an option:\n" +
                    "1) Add a meal\n" +
                    "2) View summary\n" +
                    "3) End day (finish)";

            int choice = readInt(menu, 1, 3);

            switch (choice) {
                case 1 -> addMealFlow(tracker);
                case 2 -> showMessage(tracker.getSummary());
                case 3 -> running = false;
            }
        }
    }

    /*
     -Handles the meal transaction process.
     -Displays available meals, validates affordability,
     -Applies the selected meal, and updates tracker data.
     -Also added emojis for easier user experience and visual appeal.
     */ // commented by Kenneth Fosuhene
    private static void addMealFlow(Tracker tracker) {
        MealOption[] meals = MealOption.values();

        StringBuilder sb = new StringBuilder("Meal Menu:\n");
        for (int i = 0; i < meals.length; i++) {
            MealOption m = meals[i];
            sb.append(String.format("%d) %s   $%.2f   %d cal%n",
                    (i + 1), m.getLabel(), m.getCost(), m.getCalories()));
        }

        int mealChoice = readInt(sb + "\nEnter meal number:", 1, meals.length);
        MealOption chosen = meals[mealChoice - 1];

        if (!tracker.canAfford(chosen)) {
            showMessage("❌ Not enough budget for " + chosen.getLabel() + ". Choose another meal.");
            return;
        }

        tracker.applyMeal(chosen);
        showMessage("✅ Added: " + chosen.getLabel());
    }

    /*
     -Displays the final end-of-day report, including total calories, remaining budget, and calorie goal status.
     */ // commented by Amr Elkheir
    private static void finalSummary(Tracker tracker) {
        showMessage(
                "--- Final Report ---\n\n" +
                tracker.getSummary() + "\n" +
                tracker.getCalorieStatusMessage()
        );
    }

    /*
     it displays a message dialog with the provided text.
     */ // commented by Amr Elkheir
    private static void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    /*
     Reads and validates an integer input within a specified range and prevents invalid entries and ensures program stability.
     */ //commented by Amr Elkheir
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, prompt);

            if (input == null) exitProgram();
            else input = input.trim();

            try {
                int val = Integer.parseInt(input);
                if (val < min || val > max) {
                    showMessage("Please enter a whole number between " + min + " and " + max + ".");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                showMessage("Invalid input. Please enter a whole number.");
            }
        }
    }

    /*
     * Reads and validates a double input within a specified range, and used for budget input with proper numeric formatting.
     */ // commented by Amr Elkheir
    private static double readDouble(String prompt, double min, double max) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, prompt);

            if (input == null) exitProgram();
            else input = input.trim();

            try {
                double val = Double.parseDouble(input);
                if (val < min || val > max) {
                    showMessage(String.format("Please enter a number between %.2f and %.2f.", min, max));
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                showMessage("Invalid input. Please enter a number (example: 15.50).");
            }
        }
    }

    /*
     * it terminates the program if the user cancels input.
     */ //commented by Amr Elkheir
    private static void exitProgram() {
        showMessage("Program closed by user.");
        System.exit(0);
    }
}