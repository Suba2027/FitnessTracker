import model.User;
import service.*;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // Services
    static UserService     userService     = new UserService();
    static ActivityService activityService = new ActivityService();
    static WorkoutService  workoutService  = new WorkoutService();
    static GoalService     goalService     = new GoalService();
    static SocialService   socialService   = new SocialService();

    static User loggedInUser = null; // tracks current session

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("|      FITNESS TRACKER APP         |");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            if (loggedInUser == null) {
                running = showAuthMenu();
            } else {
                showMainMenu();
            }
        }

        db.DBConnection.closeConnection();
        System.out.println("Goodbye!");
    }

    // ─── AUTH MENU (before login) ───────────────────────────
    static boolean showAuthMenu() {
        System.out.println("\n1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1": handleRegister(); break;
            case "2": handleLogin();    break;
            case "3": return false;
            default:  System.out.println("Invalid option.");
        }
        return true;
    }

    // ─── MAIN MENU (after login) ─────────────────────────────
    static void showMainMenu() {
        System.out.println("\n====================================");
        System.out.println("  Welcome, " + loggedInUser.getUsername());
        System.out.println("  ====================================");
        System.out.println("  1. Log Activity");
        System.out.println("  2. View My Activities");
        System.out.println("  3. Create Workout Plan");
        System.out.println("  4. View Workout Plans");
        System.out.println("  5. Set a Goal");
        System.out.println("  6. View My Goals");
        System.out.println("  7. Add Friend");
        System.out.println("  8. View Friends");
        System.out.println("  9. Create Challenge");
        System.out.println(" 10. View All Challenges");
        System.out.println(" 11. Logout");
        System.out.println("====================================");
        System.out.print("Choose: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":  handleLogActivity();       break;
            case "2":  activityService.viewActivities(loggedInUser.getUserId()); break;
            case "3":  handleCreateWorkout();     break;
            case "4":  workoutService.viewPlans(loggedInUser.getUserId()); break;
            case "5":  handleSetGoal();           break;
            case "6":  goalService.viewGoals(loggedInUser.getUserId()); break;
            case "7":  handleAddFriend();         break;
            case "8":  socialService.viewFriends(loggedInUser.getUserId()); break;
            case "9":  handleCreateChallenge();   break;
            case "10": socialService.viewChallenges(); break;
            case "11": loggedInUser = null; System.out.println("Logged out."); break;
            default:   System.out.println("Invalid option.");
        }
    }

    // ─── HANDLERS ────────────────────────────────────────────

    static void handleRegister() {
        System.out.println("\n--- Register ---");
        System.out.print("Username    : "); String username = scanner.nextLine().trim();
        System.out.print("Password    : "); String password = scanner.nextLine().trim();
        System.out.print("Age         : "); int age = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Weight (kg) : "); double weight = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Height (cm) : "); double height = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Fitness Goal: "); String goal = scanner.nextLine().trim();

        loggedInUser = userService.register(username, password, age, weight, height, goal);
    }

    static void handleLogin() {
        System.out.println("\n--- Login ---");
        System.out.print("Username: "); String username = scanner.nextLine().trim();
        System.out.print("Password: "); String password = scanner.nextLine().trim();
        loggedInUser = userService.login(username, password);
    }

    static void handleLogActivity() {
        System.out.println("\n--- Log Activity ---");
        System.out.print("Type (running/walking/cycling/swimming): "); String type = scanner.nextLine().trim();
        System.out.print("Duration (mins) : "); int duration = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Distance (km)   : "); double distance = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Calories burned : "); double calories = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Pace            : "); double pace = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Heart rate (bpm): "); int heartRate = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Date (YYYY-MM-DD): "); String date = scanner.nextLine().trim();

        activityService.logActivity(loggedInUser.getUserId(), type, duration,
                distance, calories, pace, heartRate, date);
    }

    static void handleCreateWorkout() {
        System.out.println("\n--- Create Workout Plan ---");
        System.out.print("Plan Name      : "); String name  = scanner.nextLine().trim();
        System.out.print("Fitness Level  : "); String level = scanner.nextLine().trim();
        System.out.print("Objective      : "); String obj   = scanner.nextLine().trim();
        System.out.print("Custom? (y/n)  : "); boolean custom = scanner.nextLine().trim().equalsIgnoreCase("y");

        workoutService.createPlan(loggedInUser.getUserId(), name, level, obj, custom);
    }

    static void handleSetGoal() {
        System.out.println("\n--- Set Goal ---");
        System.out.print("Goal Type (weight/distance/calories): "); String type   = scanner.nextLine().trim();
        System.out.print("Target Value                        : "); double target = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Deadline (YYYY-MM-DD)               : "); String deadline = scanner.nextLine().trim();

        goalService.setGoal(loggedInUser.getUserId(), type, target, deadline);
    }

    static void handleAddFriend() {
        System.out.println("\n--- Add Friend ---");
        System.out.print("Enter friend's username: ");
        String friendUsername = scanner.nextLine().trim();
        socialService.addFriend(loggedInUser.getUserId(), friendUsername);
    }

    static void handleCreateChallenge() {
        System.out.println("\n--- Create Challenge ---");
        System.out.print("Title      : "); String title = scanner.nextLine().trim();
        System.out.print("Description: "); String desc  = scanner.nextLine().trim();
        socialService.createChallenge(loggedInUser.getUserId(), title, desc);
    }
}