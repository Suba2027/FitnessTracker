package service;

import db.SocialDAO;
import db.UserDAO;
import model.Challenge;
import model.User;
import java.util.List;

public class SocialService {
    private SocialDAO socialDAO = new SocialDAO();
    private UserDAO   userDAO   = new UserDAO();

    public void addFriend(int userId, String friendUsername) {
        User friend = userDAO.findByUsername(friendUsername);
        if (friend == null) {
            System.out.println("User '" + friendUsername + "' not found.");
            return;
        }
        if (friend.getUserId() == userId) {
            System.out.println("You cannot add yourself as a friend.");
            return;
        }
        boolean success = socialDAO.addFriend(userId, friend.getUserId());
        if (success) System.out.println("Friend added: " + friendUsername);
    }

    public void viewFriends(int userId) {
        List<String> friends = socialDAO.getFriends(userId);
        if (friends.isEmpty()) {
            System.out.println("No friends added yet.");
            return;
        }
        System.out.println("\n--- Your Friends ---");
        for (String f : friends) System.out.println("  • " + f);
    }

    public Challenge createChallenge(int userId, String title, String description) {
        Challenge challenge = new Challenge(userId, title, description);
        boolean success = socialDAO.saveChallenge(challenge);
        if (success) {
            System.out.println("Challenge created: " + title);
            return challenge;
        }
        return null;
    }

    public void viewChallenges() {
        List<Challenge> list = socialDAO.getAllChallenges();
        if (list.isEmpty()) {
            System.out.println("No challenges available.");
            return;
        }
        System.out.println("\n--- All Challenges ---");
        for (Challenge c : list) System.out.println(c);
    }
}