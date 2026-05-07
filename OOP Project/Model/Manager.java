import java.io.Serializable;
import java.util.Scanner;

public class Manager extends Employee implements Serializable {
    private ManagerType managerType;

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
            System.out.println("3. Send Message");
            System.out.println("4. Exit");
            
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter title: "); String title = sc.nextLine();
                System.out.print("Enter content: "); String content = sc.nextLine();
                System.out.print("Topic (ACADEMIC, RESEARCH, SOCIAL, URGENT): ");
                NewsTopic topic = NewsTopic.valueOf(sc.nextLine().toUpperCase());
                
                News news = new News(title, content, topic);
                NewsManager.getInstance().addNews(news);
                System.out.println("News added and observers notified!");
            } 
            else if (choice.equals("2")) {
                generateReport();
            }
            else if (choice.equals("4")) break;
        }
    }

    private void generateReport() {
        System.out.println("--- Statistical Report ---");
        // Здесь логика подсчета среднего GPA или количества студентов из UniversityDatabase
        UniversityDatabase.getInstance().addLog("Manager " + getId() + " generated report.");
    }

    @Override
    public String getRoleInfo() {
        return "Manager: " + managerType;
    }
}
