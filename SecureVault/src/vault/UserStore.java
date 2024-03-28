package SecureVault.src.vault;
import java.util.*;
import java.io.*;

public class UserStore {
    private static final String File = "data/users.dat";

    private Map<String, User> users = new HashMap<>();

    public UserStore() {
        load();
    }

    @SuppressWarnings("unchecked")
    private void load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(File))) {
            users = (Map<String, User>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("User data file not found, starting with an empty user store.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading user data: " + e.getMessage());
        }
    }

    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(File))) {
            oos.writeObject(users);
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }
    }

    public void addUser(User user) {
        users.put(user.getUsername(), user);
        save();
    }
    public User getUser(String username) {
        return users.get(username);
    }
    public boolean userExists(String username) {
        return users.containsKey(username);
    }
}
