package service;

import db.ActivityDAO;
import model.Activity;
import java.util.List;

public class ActivityService {
    private ActivityDAO activityDAO = new ActivityDAO();

    public Activity logActivity(int userId, String type, int durationMins, double distanceKm,
                                double caloriesBurned, double pace, int heartRate, String date) {
        Activity activity = new Activity(userId, type, durationMins, distanceKm,
                caloriesBurned, pace, heartRate, date);
        boolean success = activityDAO.save(activity);
        if (success) {
            System.out.println("Activity logged successfully!");
            return activity;
        }
        return null;
    }

    public void viewActivities(int userId) {
        List<Activity> list = activityDAO.getByUser(userId);
        if (list.isEmpty()) {
            System.out.println("No activities found.");
            return;
        }
        System.out.println("\n--- Your Activities ---");
        for (Activity a : list) System.out.println(a);
    }
}