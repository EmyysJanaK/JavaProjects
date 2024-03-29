import java.security.MessageDigest;

import java.util.Scanner;


public class AuthService {
    
    private UserStore userStore;

    public AuthService(UserStore userStore) {
        this.userStore = userStore;
    }

    public String hashPassword(String password) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(password.getBytes("UTF-8"));
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }

    public User login(String username, String password) throws Exception {
        User user = userStore.getUser(username);
        if (user != null && user.getPassword().equals(hashPassword(password))) {
            return user;
        } else {
            throw new Exception("Invalid username or password");
        }
    }

    public void register(String username, String password, String role) throws Exception {
        if (userStore.userExists(username)) {
            throw new Exception("Username already exists");
        }
        String hashedPassword = hashPassword(password);
        User newUser = new User(username, hashedPassword, role);
        userStore.addUser(newUser);
    }


}
