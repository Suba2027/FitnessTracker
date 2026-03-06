package service;

import db.WorkoutDAO;
import model.WorkoutPlan;
import java.util.List;

public class WorkoutService {
    private WorkoutDAO workoutDAO = new WorkoutDAO();

    public WorkoutPlan createPlan(int userId, String planName, String fitnessLevel,
                                  String objective, boolean isCustom) {
        WorkoutPlan plan = new WorkoutPlan(userId, planName, fitnessLevel, objective, isCustom);
        boolean success = workoutDAO.save(plan);
        if (success) {
            System.out.println("Workout plan created: " + planName);
            return plan;
        }
        return null;
    }

    public void viewPlans(int userId) {
        List<WorkoutPlan> list = workoutDAO.getByUser(userId);
        if (list.isEmpty()) {
            System.out.println("No workout plans found.");
            return;
        }
        System.out.println("\n--- Your Workout Plans ---");
        for (WorkoutPlan p : list) System.out.println(p);
    }
}