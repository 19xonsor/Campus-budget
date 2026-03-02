// developer: Amr Elkheir
// Logic Developer: Kenneth Fosuhene

import java.util.ArrayList;
import java.util.List;

// Handles budget tracking, calorie tracking, and final summary reporting 
public class Tracker {

    private final double startingBudget;
    private double remainingBudget;

    private final int calorieGoal;
    private int totalCalories;

    private final Gender gender;

    // Stores selected meals for summary display
    private final List<MealOption> meals = new ArrayList<>();

    // Used to calculate jogging distance if calorie goal is exceeded
    private static final double CALORIES_PER_MILE = 100.0;

    public Tracker(double budget, int calorieGoal, Gender gender) {
        this.startingBudget = budget;
        this.remainingBudget = budget;
        this.calorieGoal = calorieGoal;
        this.gender = gender;
        this.totalCalories = 0;
    }

    // Returns true if the selected meal is within remaining budget
    public boolean canAfford(MealOption meal) {
        return meal.getCost() <= remainingBudget;
    }

    // Applies a meal: updates budget, calories, and meal history
    public void applyMeal(MealOption meal) {
        meals.add(meal);
        remainingBudget -= meal.getCost();
        totalCalories += meal.getCalories();
    }

    public double getRemainingBudget() { return remainingBudget; }
    public int getTotalCalories() { return totalCalories; }
    public int getCalorieGoal() { return calorieGoal; }
    public String getGenderLabel() { return gender.getLabel(); }

    // Builds final summary string for output
    public String getSummary() {
        StringBuilder sb = new StringBuilder();

        sb.append("Meals selected:\n");
        if (meals.isEmpty()) {
            sb.append("- (none)\n");
        } else {
            for (MealOption m : meals) {
                sb.append(String.format("- %s ($%.2f, %d cal)%n",
                        m.getLabel(), m.getCost(), m.getCalories()));
            }
        }

        sb.append("\nTotals:\n");
        sb.append(String.format("Starting budget: $%.2f%n", startingBudget));
        sb.append(String.format("Remaining budget: $%.2f%n", remainingBudget));
        sb.append("Total calories: ").append(totalCalories).append("\n");
        sb.append("Calorie goal (").append(gender.getLabel()).append("): ").append(calorieGoal).append("\n");

        return sb.toString();
    }

    // Determines if user is under, at, or over calorie goal
    public String getCalorieStatusMessage() {

        if (totalCalories < calorieGoal) {
            return "You are under your daily calorie goal. Keep it up!";
        }

        if (totalCalories == calorieGoal) {
            return "Great job! You met your daily calorie goal exactly!";
        }

        int over = totalCalories - calorieGoal;
        double miles = over / CALORIES_PER_MILE;

        return String.format(
                "You exceeded your goal by %d calories.%n" +
                "To burn it off (100 cal per mile), jog about %.2f miles.",
                over, miles
        );
    }
}