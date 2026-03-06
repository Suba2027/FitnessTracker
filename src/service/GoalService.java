package service;

import db.GoalDAO;
import model.Goal;
import java.util.List;

public class GoalService {
    private GoalDAO goalDAO = new GoalDAO();

    public Goal setGoal(int userId, String goalType, double targetValue, String deadline) {
        Goal goal = new Goal(userId, goalType, targetValue, 0, deadline, "IN_PROGRESS");
        boolean success = goalDAO.save(goal);
        if (success) {
            System.out.println("Goal set! " + goalType + " → target: " + targetValue);
            return goal;
        }
        return null;
    }

    public void viewGoals(int userId) {
        List<Goal> list = goalDAO.getByUser(userId);
        if (list.isEmpty()) {
            System.out.println("No goals found.");
            return;
        }
        System.out.println("\n--- Your Goals ---");
        for (Goal g : list) System.out.println(g);
    }
}