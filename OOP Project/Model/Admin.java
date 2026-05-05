import java.io.*;
import java.util.*;

public class Admin extends Employee {

    private UserFactory userFactory = new UserFactory();

    public Admin() {
        super();
    }

    public Admin(String id, String password, String firstName, String lastName, String email) {
        super(id, password, firstName, lastName, email);
    }

@Override
public void showMenu() {
    Scanner sc = new Scanner(System.in);
    while (true) {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. Add User");
        System.out.println("2. Remove User");
        System.out.println("3. Update User");
        System.out.println("4. View Log Files");
        System.out.println("5. Exit to Main Menu");
        
        System.out.print("Choose option: ");
        String choice = sc.nextLine();

        if (choice.equals("1")) {
            try {
                System.out.print("Enter type (STUDENT, TEACHER, MANAGER, ADMIN): ");
                UserType type = UserType.valueOf(sc.nextLine().trim().toUpperCase());
                
                requestUserDetailsAndCreate(type); 
                
            } catch (IllegalArgumentException e) {
                System.out.println("Error: Invalid user type. Please try again.");
            }
        } 
        else if (choice.equals("2")) {
            System.out.print("Enter ID of user to remove: ");
            String idToRemove = sc.nextLine();
            User target = UniversityDatabase.getInstance().getUsers().stream()
                    .filter(u -> u.getId().equals(idToRemove))
                    .findFirst().orElse(null);
            
            if (target != null) removeUser(target);
            else System.out.println("User not found.");
        }
        else if (choice.equals("3")) {
            System.out.print("Enter ID of user to update: ");
            String idToUpdate = sc.nextLine();
            User target = UniversityDatabase.getInstance().getUserById(idToUpdate);
            
            if (target != null) {
                updateUser(target);
            } else {
                System.out.println("User not found.");
            }
        }
        else if (choice.equals("4")) seeLogs();
        else if (choice.equals("5")) break;
    }
}

@Override
public String getRoleInfo() {
    return "System Administrator (Full Access)";
}

    public void seeLogs() {
        System.out.println("--- System Action Logs ---");
        List<String> logs = UniversityDatabase.getInstance().getLogs();
        if (logs.isEmpty()) {
            System.out.println("No logs available.");
        } else {
            logs.forEach(System.out::println);
        }
    }

private void requestUserDetailsAndCreate(UserType type) {
    Scanner sc = new Scanner(System.in);
    System.out.println("--- Registering " + type + " ---");
    System.out.print("Enter ID: "); String id = sc.nextLine();
    System.out.print("Enter Password: "); String pass = sc.nextLine();
    System.out.print("First Name: "); String fn = sc.nextLine();
    System.out.print("Last Name: "); String ln = sc.nextLine();
    System.out.print("Email: "); String email = sc.nextLine();

    User newUser = userFactory.createUser(type, id, pass, fn, ln, email);
    
    if (newUser != null) {
        addUser(newUser); 
    } else {
        System.out.println("Error: Could not create user.");
    }
}

public void addUser(User u) {
    UniversityDatabase.getInstance().getUsers().add(u);
    UniversityDatabase.getInstance().addLog("Admin " + getId() + " added user: " + u.getId());
    System.out.println("User " + u.getId() + " added successfully.");
}

    public void removeUser(User u) {
        if (UniversityDatabase.getInstance().getUsers().remove(u)) {
            UniversityDatabase.getInstance().addLog("Admin " + getId() + " removed user: " + u.getId());
            System.out.println("User removed.");
        }
    }

public void updateUser(User u) {
    Scanner sc = new Scanner(System.in);
    System.out.println("--- Updating User: " + u.getId() + " ---");
    System.out.println("1. Change Password");
    System.out.println("2. Change First Name");
    System.out.println("3. Change Last Name");
    System.out.println("4. Cancel");
    
    System.out.print("Choose option: ");
    String choice = sc.nextLine();

    switch (choice) {
        case "1" -> {
            System.out.print("Enter new password: ");
            u.setPassword(sc.nextLine());
            System.out.println("Password updated.");
        }
        case "2" -> {
            System.out.print("Enter new first name: ");
            u.setFirstName(sc.nextLine());
            System.out.println("First name updated.");
        }
        case "3" -> {
            System.out.print("Enter new last name: ");
            u.setLastName(sc.nextLine());
            System.out.println("Last name updated.");
        }
        case "4" -> { return; }
        default -> {
            System.out.println("Invalid choice.");
            return;
        }
    }

    UniversityDatabase.getInstance().addLog("Admin " + getId() + " updated details for user: " + u.getId());
}
}
