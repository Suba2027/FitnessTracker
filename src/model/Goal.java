package model;

public class Goal {
    private int goalId;
    private int userId;
    private String goalType;
    private double targetValue;
    private double currentValue;
    private String deadline;
    private String status;

    public Goal(int userId, String goalType, double targetValue, double currentValue,
                String deadline, String status) {
        this.userId       = userId;
        this.goalType     = goalType;
        this.targetValue  = targetValue;
        this.currentValue = currentValue;
        this.deadline     = deadline;
        this.status       = status;
    }

    public int getGoalId()                      { return goalId; }
    public void setGoalId(int goalId)           { this.goalId = goalId; }
    public int getUserId()                      { return userId; }
    public String getGoalType()                 { return goalType; }
    public double getTargetValue()              { return targetValue; }
    public double getCurrentValue()             { return currentValue; }
    public void setCurrentValue(double v)       { this.currentValue = v; }
    public String getDeadline()                 { return deadline; }
    public String getStatus()                   { return status; }
    public void setStatus(String status)        { this.status = status; }

    @Override
    public String toString() {
        return String.format("Goal[%d] %s | Target: %.1f | Current: %.1f | Deadline: %s | Status: %s",
                goalId, goalType, targetValue, currentValue, deadline, status);
    }
}