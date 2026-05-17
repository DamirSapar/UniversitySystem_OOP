package users;
import java.io.*;
import java.util.*;

import management.UserFactory;
import management.UniversityDatabase;
import research.ResearcherDecorator;
import utils.Console;
import utils.Exception;
import utils.UserType;
import utils.TeacherTitle;

public class Admin extends Employee {
    private static final long serialVersionUID = 1L;
    private final UserFactory userFactory = new UserFactory();

    public Admin() { super(); }

    public Admin(String id, String password, String firstName, String lastName, String email) {
        super(id, password, firstName, lastName, email);
    }

    @Override
    public void showMenu() {
        Scanner sc = Console.SCANNER;
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add User");
            System.out.println("2. Remove User");
            System.out.println("3. Update User");
            System.out.println("4. View Log Files");
            System.out.println("5. List Users");
            System.out.println("6. Exit to Main Menu");
            System.out.print("Choose option: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                try {
                    System.out.print("Enter type (STUDENT, TEACHER, MANAGER, ADMIN, RESEARCHER_EMPLOYEE): ");
                    UserType type = UserType.valueOf(sc.nextLine().trim().toUpperCase());
                    requestUserDetailsAndCreate(type);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: Invalid user type.");
                }
            } else if (choice.equals("2")) {
                System.out.print("Enter ID of user to remove: ");
                User target = UniversityDatabase.getInstance().getUserById(sc.nextLine().trim());
                if (target != null) removeUser(target);
                else System.out.println("User not found.");
            } else if (choice.equals("3")) {
                System.out.print("Enter ID of user to update: ");
                User target = UniversityDatabase.getInstance().getUserById(sc.nextLine().trim());
                if (target != null) updateUser(target);
                else System.out.println("User not found.");
            } else if (choice.equals("4")) {
                seeLogs();
            } else if (choice.equals("5")) {
                for (User u : UniversityDatabase.getInstance().getUsers()) System.out.println(u + " | " + u.getRoleInfo());
            } else if (choice.equals("6")) {
                UniversityDatabase.getInstance().save();
                break;
            }
        }
    }

    @Override
    public String getRoleInfo() { return "System Administrator (Full Access)"; }

    public void seeLogs() {
        System.out.println("--- System Action Logs ---");
        List<String> logs = UniversityDatabase.getInstance().getLogs();
        if (logs.isEmpty()) System.out.println("No logs available.");
        else for (String log : logs) System.out.println(log);
    }

    private void requestUserDetailsAndCreate(UserType type) {
        Scanner sc = Console.SCANNER;
        System.out.println("--- Registering " + type + " ---");
        System.out.print("Enter ID: "); String id = sc.nextLine();
        System.out.print("Enter Password: "); String pass = sc.nextLine();
        System.out.print("First Name: "); String fn = sc.nextLine();
        System.out.print("Last Name: "); String ln = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();

        User newUser = userFactory.createUser(type, id, pass, fn, ln, email);

        if (newUser instanceof Teacher) {
            Teacher t = (Teacher) newUser;
            System.out.print("Enter Title (TUTOR, LECTOR, SENIOR_LECTOR, PROFESSOR): ");
            try {
                TeacherTitle title = TeacherTitle.valueOf(sc.nextLine().trim().toUpperCase());
                t.setTitle(title);
                
                if (title == TeacherTitle.PROFESSOR) {
                    newUser = new ResearcherDecorator(t);
                }
            } catch (Exception e) {
                System.out.println("Invalid title, set to TUTOR by default.");
            }
        }

        if (newUser != null) addUser(newUser);
    }

    public void addUser(User u) {
        UniversityDatabase.getInstance().addUser(u);
        UniversityDatabase.getInstance().addLog("Admin " + getId() + " added user: " + u.getId());
        System.out.println("User " + u.getId() + " added successfully.");
    }

    public void removeUser(User u) {
    if (UniversityDatabase.getInstance().getUsers().remove(u)) {
        if (u instanceof ResearcherDecorator) {
            UniversityDatabase.getInstance().getResearchers().remove(u);
        }
        UniversityDatabase.getInstance().addLog("Admin " + getId() + " removed user: " + u.getId());
        System.out.println("User removed.");
    }
}

    public void updateUser(User u) {
        Scanner sc = Console.SCANNER;
        System.out.println("--- Updating User: " + u.getId() + " ---");
        System.out.println("1. Change Password");
        System.out.println("2. Change First Name");
        System.out.println("3. Change Last Name");
        if (!(u instanceof ResearcherDecorator)) {
            System.out.println("R. Make this user a Researcher");
        }
        System.out.println("4. Cancel");
        System.out.print("Choose option: ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("R") && !(u instanceof ResearcherDecorator)) {
            ResearcherDecorator rd = new ResearcherDecorator(u);
            UniversityDatabase.getInstance().getUsers().remove(u);
            UniversityDatabase.getInstance().addUser(rd);
            System.out.println("User is now a Researcher.");
        } else {
            switch (choice) {
                case "1":
                    System.out.print("Enter new password: ");
                    u.setPassword(sc.nextLine());
                    break;
                case "2":
                    System.out.print("Enter new first name: ");
                    u.setFirstName(sc.nextLine());
                    break;
                case "3":
                    System.out.print("Enter new last name: ");
                    u.setLastName(sc.nextLine());
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid choice.");
                    return;
            }
        }
        UniversityDatabase.getInstance().addLog("Admin " + getId() + " updated user: " + u.getId());
        System.out.println("User updated.");
    }
}
