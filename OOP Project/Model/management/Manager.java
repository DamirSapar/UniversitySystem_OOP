package management;
import java.io.Console;
import java.io.Serializable;
import java.util.Scanner;

import users.Employee;
import users.Student;
import users.User;
import utils.ManagerType;

import java.util.*;

public class Manager extends Employee {
    private static final long serialVersionUID = 1L;
    private ManagerType managerType = ManagerType.OR;

    public Manager() { super(); }

    public Manager(String id, String password, String firstName, String lastName, String email) {
        super(id, password, firstName, lastName, email);
    }

    public Manager(String id, String password, String firstName, String lastName, String email, ManagerType type) {
        super(id, password, firstName, lastName, email);
        this.managerType = type;
    }

    @Override
    public void showMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Manager Menu ---");
            System.out.println("1. Add News");
            System.out.println("2. View Statistical Report");
            System.out.println("3. View News");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                try {
                    System.out.print("Enter title: "); String title = sc.nextLine();
                    System.out.print("Enter content: "); String content = sc.nextLine();
                    System.out.print("Topic (ACADEMIC, RESEARCH, SOCIAL, URGENT): ");
                    NewsTopic topic = NewsTopic.valueOf(sc.nextLine().trim().toUpperCase());
                    News news = new News(title, content, topic);
                    NewsManager.getInstance().addNews(news);
                    UniversityDatabase.getInstance().addNews(news);
                    System.out.println("News added and observers notified.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid topic.");
                }
            } else if (choice.equals("2")) {
                generateReport();
            } else if (choice.equals("3")) {
                System.out.println(viewNews());
            } else if (choice.equals("4")) {
                UniversityDatabase.getInstance().save();
                break;
            }
        }
    }

    public void generateReport() {
        UniversityDatabase db = UniversityDatabase.getInstance();
        int students = 0;
        double totalGpa = 0;
        int gpaCount = 0;
        for (User u : db.getUsers()) {
            if (u instanceof Student) {
                students++;
                totalGpa += ((Student) u).getGpa();
                gpaCount++;
            }
        }
        System.out.println("--- Statistical Report ---");
        System.out.println("Users: " + db.getUsers().size());
        System.out.println("Students: " + students);
        System.out.println("Courses: " + db.getCourses().size());
        System.out.printf(Locale.US, "Average GPA: %.2f\n", gpaCount == 0 ? 0 : totalGpa / gpaCount);
        UniversityDatabase.getInstance().addLog("Manager " + getId() + " generated report.");
    }

    @Override
    public String getRoleInfo() { return "Manager: " + managerType; }

    public ManagerType getManagerType() { return managerType; }
    public void setManagerType(ManagerType managerType) { this.managerType = managerType; }
}
