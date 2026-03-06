package db;

import model.Activity;
import java.sql.*;
import java.util.*;

public class ActivityDAO {
    private Connection conn;

    public ActivityDAO() {
        this.conn = DBConnection.getConnection();
    }

    public boolean save(Activity activity) {
        if (conn == null) { System.out.println("DB not connected."); return false; }
        String sql = "INSERT INTO activity (user_id, type, duration_mins, distance_km, " +
                "calories_burned, pace, heart_rate, activity_date) VALUES (?,?,?,?,?,?,?,?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, activity.getUserId());
            stmt.setString(2, activity.getType());
            stmt.setInt(3, activity.getDurationMins());
            stmt.setDouble(4, activity.getDistanceKm());
            stmt.setDouble(5, activity.getCaloriesBurned());
            stmt.setDouble(6, activity.getPace());
            stmt.setInt(7, activity.getHeartRate());
            stmt.setString(8, activity.getActivityDate());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) activity.setActivityId(rs.getInt(1));
            return true;
        } catch (SQLException e) {
            System.out.println("Error saving activity: " + e.getMessage());
            return false;
        }
    }

    public List<Activity> getByUser(int userId) {
        List<Activity> list = new ArrayList<>();
        if (conn == null) return list;
        String sql = "SELECT * FROM activity WHERE user_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Activity a = new Activity(
                        rs.getInt("user_id"),
                        rs.getString("type"),
                        rs.getInt("duration_mins"),
                        rs.getDouble("distance_km"),
                        rs.getDouble("calories_burned"),
                        rs.getDouble("pace"),
                        rs.getInt("heart_rate"),
                        rs.getString("activity_date")
                );
                a.setActivityId(rs.getInt("activity_id"));
                list.add(a);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching activities: " + e.getMessage());
        }
        return list;
    }
}