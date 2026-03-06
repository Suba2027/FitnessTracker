package db;

import model.WorkoutPlan;
import java.sql.*;
import java.util.*;

public class WorkoutDAO {
    private Connection conn;

    public WorkoutDAO() {
        this.conn = DBConnection.getConnection();
    }

    public boolean save(WorkoutPlan plan) {
        if (conn == null) { System.out.println("DB not connected."); return false; }
        String sql = "INSERT INTO workout_plan (user_id, plan_name, fitness_level, objective, is_custom) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, plan.getUserId());
            stmt.setString(2, plan.getPlanName());
            stmt.setString(3, plan.getFitnessLevel());
            stmt.setString(4, plan.getObjective());
            stmt.setBoolean(5, plan.isCustom());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) plan.setPlanId(rs.getInt(1));
            return true;
        } catch (SQLException e) {
            System.out.println("Error saving workout plan: " + e.getMessage());
            return false;
        }
    }

    public List<WorkoutPlan> getByUser(int userId) {
        List<WorkoutPlan> list = new ArrayList<>();
        if (conn == null) return list;
        String sql = "SELECT * FROM workout_plan WHERE user_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                WorkoutPlan p = new WorkoutPlan(
                        rs.getInt("user_id"),
                        rs.getString("plan_name"),
                        rs.getString("fitness_level"),
                        rs.getString("objective"),
                        rs.getBoolean("is_custom")
                );
                p.setPlanId(rs.getInt("plan_id"));
                list.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching workout plans: " + e.getMessage());
        }
        return list;
    }
}