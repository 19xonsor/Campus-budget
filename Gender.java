// ------------------------------
// Developer: Ryan Do
// ------------------------------

/*
The Gender enum defines available gender options and associates each with a recommended daily calorie goal and display label. 
It supports organized data management and ensures consistent calorie tracking based on user selection.
 */
public enum Gender {

    WOMAN(2000, "Female"),
    MAN(2500, "Male");

    private final int calorieGoal;
    private final String label;

    Gender(int calorieGoal, String label) {
        this.calorieGoal = calorieGoal;
        this.label = label;
    }

    public int getCalorieGoal() { return calorieGoal; }
    public String getLabel() { return label; }
}