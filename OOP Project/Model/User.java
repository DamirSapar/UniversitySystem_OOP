import java.io.*;
import java.io.Serializable;
import java.util.*;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private final List<String> notifications = new ArrayList<>();

    public User() {}

    public User(String id, String password, String firstName, String lastName, String email) {
        this.id = id;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getId() { return id; }
    public String getPassword() { return password; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getUsername() { return firstName; }
    public String getEmail() { return email; }
    public List<String> getNotifications() { return notifications; }

    public void setId(String id) { this.id = id; }
    public void setPassword(String password) { this.password = password; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }

    public boolean login(String id, String password) {
        boolean ok = Objects.equals(this.id, id) && Objects.equals(this.password, password);
        UniversityDatabase.getInstance().addLog((ok ? "Successful" : "Failed") + " login attempt for ID: " + id);
        return ok;
    }

    public void logout() {
        UniversityDatabase.getInstance().addLog("User " + id + " logged out.");
    }

    public void update(String message) {
        notifications.add(message);
    }

    public void viewNotifications() {
        System.out.println("--- Notifications for " + firstName + " ---");
        if (notifications.isEmpty()) {
            System.out.println("No notifications.");
        } else {
            for (String n : notifications) System.out.println("- " + n);
        }
    }

    public String viewNews() {
        StringBuilder sb = new StringBuilder();
        List<News> list = UniversityDatabase.getInstance().getNews();
        if (list.isEmpty()) return "No news yet.";
        for (News n : list) sb.append(n).append("\n");
        return sb.toString();
    }

    public abstract void showMenu();
    public abstract String getRoleInfo();

    @Override
    public String toString() {
        return String.format("%s[ID=%s, name=%s %s, email=%s]", getClass().getSimpleName(), id, firstName, lastName, email);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
