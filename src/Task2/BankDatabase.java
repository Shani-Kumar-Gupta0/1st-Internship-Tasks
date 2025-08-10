package Task2;

import java.util.HashMap;

public class BankDatabase {
    final private HashMap<String, User> users;

    public BankDatabase() {
        users = new HashMap<>();

        // Add default users for testing
        users.put("user1", new User("user1", "1234", 1000.00));
        users.put("user2", new User("user2", "5678", 1500.00));
    }

    public User authenticateUser(String userId, String pin) {
        User user = users.get(userId);
        if (user != null && user.validatePin(pin)) {
            return user;
        }
        return null;
    }

    public User getUser(String userId) {
        return users.get(userId);
    }
}

