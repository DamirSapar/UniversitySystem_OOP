import java.util.Scanner;
import java.io.Console;
import java.util.*;

import users.*;
import academic.*;
import management.*;
import research.*;
import utils.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static User currentUser;

    public static void main(String[] args) {
        UniversityDatabase.load();
        seedIfEmpty();

        System.out.println("Welcome to the University Research-Oriented System!");
        System.out.println("Demo accounts: admin/admin123, s1/123, t1/123, m1/123");

        while (true) {
            if (currentUser == null) {
                loginMenu();
            } else {
                currentUser.showMenu();
                currentUser.logout();
                currentUser = null;
            }
        }
    }

    private static void seedIfEmpty() {
        UniversityDatabase db = UniversityDatabase.getInstance();
        if (!db.getUsers().isEmpty()) return;

        Admin admin = new Admin("admin", "admin123", "System", "Admin", "admin@university.kz");
        Student student = new Student("s1", "123", "Aruzhan", "Student", "s1@university.kz");
        Teacher teacher = new Teacher("t1", "123", "Dana", "Teacher", "t1@university.kz");
        Teacher prof = new Teacher("t2", "124", "Banan", "Teacher", "t2@university.kz", TeacherTitle.PROFESSOR);
        ResearcherDecorator teacher2 = new ResearcherDecorator(prof);
        Manager manager = new Manager("m1", "123", "Miras", "Manager", "m1@university.kz", ManagerType.OR);

        Course oop = new Course("CS101", "Object-Oriented Programming", 5);
        Course dbs = new Course("CS102", "Database Systems", 5);
        oop.addInstructor(teacher);
        dbs.addInstructor(teacher);

        db.addUser(admin);
        db.addUser(student);
        db.addUser(teacher);
        db.addUser(teacher2);
        db.addUser(manager);
        db.addCourse(oop);
        db.addCourse(dbs);
        db.addLog("Initial demo data created.");
        db.save();
    }

    private static void loginMenu() {
        System.out.println("\n--- Login (or type EXIT to close system) ---");
        System.out.print("Enter ID: ");
        String id = sc.nextLine().trim();

        if (id.equalsIgnoreCase("EXIT")) {
            System.out.println("Saving data and exiting...");
            UniversityDatabase.getInstance().save();
            System.exit(0);
        }

        System.out.print("Enter Password: ");
        String pass = sc.nextLine().trim();

        for (User u : UniversityDatabase.getInstance().getUsers()) {
            if (u.login(id, pass)) {
                currentUser = u;
                return;
            }
        }
        System.out.println("Invalid ID or Password.");
    }
}
