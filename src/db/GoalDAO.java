package db;

import model.Goal;
import java.sql.*;
import java.util.*;

public class GoalDAO {
    private Connection conn;

    public GoalDAO() {
        this.conn = DBConnection.getConnection();
    }

    public boolean save(Goal goal) {
        if (conn == null) { System.out.println("DB not connected."); return false; }
        String sql = "INSERT INTO goal (user_id, goal_type, target_value, current_value, deadline, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, goal.getUserId());
            stmt.setString(2, goal.getGoalType());
            stmt.setDouble(3, goal.getTargetValue());
            stmt.setDouble(4, goal.getCurrentValue());
            stmt.setString(5, goal.getDeadline());
            stmt.setString(6, goal.getStatus());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) goal.setGoalId(rs.getInt(1));
            return true;
        } catch (SQLException e) {
            System.out.println("Error saving goal: " + e.getMessage());
            return false;
        }
    }

    public List<Goal> getByUser(int userId) {
        List<Goal> list = new ArrayList<>();
        if (conn == null) return list;
        String sql = "SELECT * FROM goal WHERE user_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Goal g = new Goal(
                        rs.getInt("user_id"),
                        rs.getString("goal_type"),
                        rs.getDouble("target_value"),
                        rs.getDouble("current_value"),
                        rs.getString("deadline"),
                        rs.getString("status")
                );
                g.setGoalId(rs.getInt("goal_id"));
                list.add(g);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching goals: " + e.getMessage());
        }
        return list;
    }
}