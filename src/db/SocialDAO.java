package db;

import model.Challenge;
import model.User;
import java.sql.*;
import java.util.*;

public class SocialDAO {
    private Connection conn;

    public SocialDAO() {
        this.conn = DBConnection.getConnection();
    }

    // Add friend
    public boolean addFriend(int userId, int friendId) {
        if (conn == null) { System.out.println("DB not connected."); return false; }
        String sql = "INSERT INTO social_friend (user_id, friend_id) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setInt(2, friendId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding friend: " + e.getMessage());
            return false;
        }
    }

    // Get friends of a user
    public List<String> getFriends(int userId) {
        List<String> friends = new ArrayList<>();
        if (conn == null) return friends;
        String sql = "SELECT u.username FROM user u " +
                "JOIN social_friend sf ON u.user_id = sf.friend_id " +
                "WHERE sf.user_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) friends.add(rs.getString("username"));
        } catch (SQLException e) {
            System.out.println("Error fetching friends: " + e.getMessage());
        }
        return friends;
    }

    // Create challenge
    public boolean saveChallenge(Challenge challenge) {
        if (conn == null) { System.out.println("DB not connected."); return false; }
        String sql = "INSERT INTO challenge (created_by, title, description) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, challenge.getCreatedBy());
            stmt.setString(2, challenge.getTitle());
            stmt.setString(3, challenge.getDescription());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) challenge.setChallengeId(rs.getInt(1));
            return true;
        } catch (SQLException e) {
            System.out.println("Error saving challenge: " + e.getMessage());
            return false;
        }
    }

    // Get all challenges
    public List<Challenge> getAllChallenges() {
        List<Challenge> list = new ArrayList<>();
        if (conn == null) return list;
        String sql = "SELECT * FROM challenge";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Challenge c = new Challenge(
                        rs.getInt("created_by"),
                        rs.getString("title"),
                        rs.getString("description")
                );
                c.setChallengeId(rs.getInt("challenge_id"));
                list.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching challenges: " + e.getMessage());
        }
        return list;
    }
}