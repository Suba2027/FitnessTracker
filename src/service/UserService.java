package service;

import db.UserDAO;
import model.User;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    public User register(String username, String password, int age,
                         double weightKg, double heightCm, String fitnessGoal) {
        // Check if username already taken
        if (userDAO.findByUsername(username) != null) {
            System.out.println("Username already taken. Try another.");
            return null;
        }
        User user = new User(username, password, age, weightKg, heightCm, fitnessGoal);
        boolean success = userDAO.register(user);
        if (success) {
            System.out.println("Registration successful! Welcome, " + username);
            return user;
        }
        return null;
    }

    public User login(String username, String password) {
        User user = userDAO.login(username, password);
        if (user != null) {
            System.out.println("Login successful! Welcome back, " + username);
        } else {
            System.out.println("Invalid username or password.");
        }
        return user;
    }

    public User findByUsername(String username) {
        return userDAO.findByUsername(username);
    }
}