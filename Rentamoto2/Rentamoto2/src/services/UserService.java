package services;
import models.User;
import java.util.ArrayList;
import java.util.List;
public class UserService {
    private static List<User> users = new ArrayList<>();
    private static int nextId = 1;
    static {
        users.add(new User(nextId++, "admin", "admin123", "Admin User", "admin"));
        users.add(new User(nextId++, "user1", "pass123", "John Doe", "customer"));
        users.add(new User(nextId++, "user2", "pass123", "Jane Smith", "customer"));
    }
    public boolean registerUser(User user) {
        try {
            if (usernameExists(user.getUsername())) {
                return false;
            }
            user.setId(nextId++);
            users.add(user);
            return true;
        } catch (Exception e) {
            System.err.println("Error registering user: " + e.getMessage());
            return false;
        }
    }
    public User login(String username, String password) {
        try {
            for (User user : users) {
                if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                    return user;
                }
            }
        } catch (Exception e) {
            System.err.println("Error during login: " + e.getMessage());
        }
        return null;
    }
    public boolean usernameExists(String username) {
        try {
            for (User user : users) {
                if (user.getUsername().equals(username)) {
                    return true;
                }
            }
        } catch (Exception e) {
            System.err.println("Error checking username: " + e.getMessage());
        }
        return false;
    }
    public boolean updateUser(User user) {
        try {
            for (int i = 0; i < users.size(); i++) {
                if (users.get(i).getId() == user.getId()) {
                    users.set(i, user);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            System.err.println("Error updating user: " + e.getMessage());
            return false;
        }
    }
    public User getUserById(int userId) {
        try {
            for (User user : users) {
                if (user.getId() == userId) {
                    return user;
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting user: " + e.getMessage());
        }
        return null;
    }
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
}