package model;

public class Activity {
    private int activityId;
    private int userId;
    private String type;
    private int durationMins;
    private double distanceKm;
    private double caloriesBurned;
    private double pace;
    private int heartRate;
    private String activityDate;

    public Activity(int userId, String type, int durationMins, double distanceKm,
                    double caloriesBurned, double pace, int heartRate, String activityDate) {
        this.userId         = userId;
        this.type           = type;
        this.durationMins   = durationMins;
        this.distanceKm     = distanceKm;
        this.caloriesBurned = caloriesBurned;
        this.pace           = pace;
        this.heartRate      = heartRate;
        this.activityDate   = activityDate;
    }

    public int getActivityId()                      { return activityId; }
    public void setActivityId(int activityId)       { this.activityId = activityId; }
    public int getUserId()                          { return userId; }
    public String getType()                         { return type; }
    public int getDurationMins()                    { return durationMins; }
    public double getDistanceKm()                   { return distanceKm; }
    public double getCaloriesBurned()               { return caloriesBurned; }
    public double getPace()                         { return pace; }
    public int getHeartRate()                       { return heartRate; }
    public String getActivityDate()                 { return activityDate; }

    @Override
    public String toString() {
        return String.format("Activity[%d] %s | Duration: %dmins | Distance: %.2fkm | " +
                        "Calories: %.0f | Pace: %.2f | HeartRate: %d | Date: %s",
                activityId, type, durationMins, distanceKm, caloriesBurned, pace, heartRate, activityDate);
    }
}