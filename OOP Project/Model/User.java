import java.io.*;
import java.util.*;

public abstract class User implements Serializable {
    private String id;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    
    private List<String> notifications = new ArrayList<>();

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
    public String getUsername(){return firstName;}
    public String getEmail(){return email;}

    public void setId(String id){this.id=id;}
    public void setPassword(String password){this.password=password;}
    public void setFirstName(String firstName){this.firstName=firstName;}
    public void setLastName(String lastName){this.lastName=lastName;}
    public void setEmail(String email){this.email=email;}
    

    public boolean login(String id, String password) {
        if (this.id.equals(id) && this.password.equals(password)) {
            UniversityDatabase.getInstance().addLog("User " + this.id + " successfully logged in.");
            return true;
        }
        UniversityDatabase.getInstance().addLog("Failed login attempt for ID: " + id);
        return false;
    }

    public void logout() {
        UniversityDatabase.getInstance().addLog("User " + this.id + " logged out.");
        System.out.println(firstName + " logged out.");
    }

    public abstract void showMenu();
    public abstract String getRoleInfo();

    public void update(String message) {
        this.notifications.add(message);
    }

    public void viewNotifications() {
        System.out.println("Notifications for " + firstName + ":");
        notifications.forEach(System.out::println);
    }

    @Override
    public String toString() {
        return String.format("User[ID: %s, Name: %s %s, Email: %s]", id, firstName, lastName, email);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}