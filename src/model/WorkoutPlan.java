package model;

public class WorkoutPlan {
    private int planId;
    private int userId;
    private String planName;
    private String fitnessLevel;
    private String objective;
    private boolean isCustom;

    public WorkoutPlan(int userId, String planName, String fitnessLevel, String objective, boolean isCustom) {
        this.userId       = userId;
        this.planName     = planName;
        this.fitnessLevel = fitnessLevel;
        this.objective    = objective;
        this.isCustom     = isCustom;
    }

    public int getPlanId()                      { return planId; }
    public void setPlanId(int planId)           { this.planId = planId; }
    public int getUserId()                      { return userId; }
    public String getPlanName()                 { return planName; }
    public String getFitnessLevel()             { return fitnessLevel; }
    public String getObjective()                { return objective; }
    public boolean isCustom()                   { return isCustom; }

    @Override
    public String toString() {
        return String.format("WorkoutPlan[%d] %s | Level: %s | Objective: %s | Custom: %s",
                planId, planName, fitnessLevel, objective, isCustom ? "Yes" : "No");
    }
}