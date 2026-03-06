package db;

import model.User;
import java.sql.*;

public class UserDAO {
    private Connection conn;

    public UserDAO() {
        this.conn = DBConnection.getConnection();
    }

    // Register new user
    public boolean register(User user) {
        if (conn == null) { System.out.println("DB not connected."); return false; }
        String sql = "INSERT INTO user (username, password, age, weight_kg, height_cm, fitness_goal) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.setInt(3, user.getAge());
            stmt.setDouble(4, user.getWeightKg());
            stmt.setDouble(5, user.getHeightCm());
            stmt.setString(6, user.getFitnessGoal());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) user.setUserId(rs.getInt(1));
            return true;
        } catch (SQLException e) {
            System.out.println("Error registering user: " + e.getMessage());
            return false;
        }
    }

    // Login — returns User if found, null if not
    public User login(String username, String password) {
        if (conn == null) { System.out.println("DB not connected."); return null; }
        String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getInt("age"),
                        rs.getDouble("weight_kg"),
                        rs.getDouble("height_cm"),
                        rs.getString("fitness_goal")
                );
                user.setUserId(rs.getInt("user_id"));
                return user;
            }
        } catch (SQLException e) {
            System.out.println("Error during login: " + e.getMessage());
        }
        return null;
    }

    // Find user by username
    public User findByUsername(String username) {
        if (conn == null) return null;
        String sql = "SELECT * FROM user WHERE username = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getInt("age"),
                        rs.getDouble("weight_kg"),
                        rs.getDouble("height_cm"),
                        rs.getString("fitness_goal")
                );
                user.setUserId(rs.getInt("user_id"));
                return user;
            }
        } catch (SQLException e) {
            System.out.println("Error finding user: " + e.getMessage());
        }
        return null;
    }
}