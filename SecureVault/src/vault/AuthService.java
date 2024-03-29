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

    
}
