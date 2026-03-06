package model;

public class User {
    private int userId;
    private String username;
    private String password;
    private int age;
    private double weightKg;
    private double heightCm;
    private String fitnessGoal;

    public User(String username, String password, int age, double weightKg, double heightCm, String fitnessGoal) {
        this.username    = username;
        this.password    = password;
        this.age         = age;
        this.weightKg    = weightKg;
        this.heightCm    = heightCm;
        this.fitnessGoal = fitnessGoal;
    }

    public int getUserId()                  { return userId; }
    public void setUserId(int userId)       { this.userId = userId; }
    public String getUsername()             { return username; }
    public String getPassword()             { return password; }
    public int getAge()                     { return age; }
    public double getWeightKg()             { return weightKg; }
    public double getHeightCm()             { return heightCm; }
    public String getFitnessGoal()          { return fitnessGoal; }

    @Override
    public String toString() {
        return String.format("User[%d] %s | Age: %d | Weight: %.1fkg | Height: %.1fcm | Goal: %s",
                userId, username, age, weightKg, heightCm, fitnessGoal);
    }
}