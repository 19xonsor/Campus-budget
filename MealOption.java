// developer: Ryan Do
// meal options enum

/*
The MealOption enum defines the available meal choices in the program and associates each option with a name, cost, and calorie value. 
It allows the system to store fixed meal data in an organized and structured way, 
supporting accurate budget tracking and calorie calculations throughout the program.
 */
public enum MealOption {
    BREAKFAST("Breakfast", 10.50, 450),
    LUNCH("Lunch", 15.50, 700),
    DINNER("Dinner", 21.50, 850);

    private final String label;
    private final double cost;
    private final int calories;

    MealOption(String label, double cost, int calories) {
        this.label = label;
        this.cost = cost;
        this.calories = calories;
    }

    public String getLabel() { return label; }
    public double getCost() { return cost; }
    public int getCalories() { return calories; }
}