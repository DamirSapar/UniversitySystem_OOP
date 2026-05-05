import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static User currentUser;

    public static void main(String[] args) {
        UniversityDatabase.load();
        
        if (UniversityDatabase.getInstance().getUsers().isEmpty()) {
            Admin defaultAdmin = new Admin("admin", "admin123", "System", "Admin", "admin@university.kz");
            UniversityDatabase.getInstance().getUsers().add(defaultAdmin);
            UniversityDatabase.getInstance().addLog("Initial system setup: Default admin created.");
        }

        System.out.println("Welcome to the University Research-Oriented System!");

        while (true) {
            if (currentUser == null) {
                loginMenu();
            } else {
                currentUser.showMenu();
                
                currentUser = null; 
            }
        }
    }

    private static void loginMenu() {
        System.out.println("\n--- Login (or type 'EXIT' to close system) ---");
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        
        if (id.equalsIgnoreCase("EXIT")) {
            System.out.println("Saving data and exiting...");
            UniversityDatabase.getInstance().save(); 
            System.exit(0); 
        }

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        for (User u : UniversityDatabase.getInstance().getUsers()) {
            if (u.login(id, pass)) {
                currentUser = u;
                return;
            }
        }
        System.out.println("Invalid ID or Password.");
    }
}