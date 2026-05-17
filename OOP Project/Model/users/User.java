package users;
import java.io.*;
import java.io.Serializable;
import java.util.*;

import management.News;
import management.UniversityDatabase;
import research.ResearchPaper;
import research.ResearcherDecorator;
import utils.CitationComparator;
import utils.Comparator;
import utils.DateComparator;
import utils.LengthComparator;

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

public void handleResearchMenu(ResearcherDecorator rd) {
    Scanner sc = new Scanner(System.in);
    while (true) {
        System.out.println("\n=== RESEARCH MENU ===");
        System.out.println("1. Print My Papers (Sorted)");
        System.out.println("2. Add New Research Paper");
        System.out.println("3. Calculate My H-Index");
        System.out.println("4. Exit Research Menu");
        System.out.print("Select: ");
        String choice = sc.nextLine();

        if (choice.equals("1")) {
            System.out.println("Sort by: 1. Date | 2. Citations | 3. Length");
            String sortType = sc.nextLine();
            Comparator comp = null;
            if (sortType.equals("1")) comp = new DateComparator();
            else if (sortType.equals("2")) comp = new CitationComparator();
            else if (sortType.equals("3")) comp = new LengthComparator();
            
            if (comp != null) rd.printPapers(comp);
        } 
        else if (choice.equals("2")) {
            System.out.print("Enter Title: "); String title = sc.nextLine();
            System.out.print("Enter Citations: "); int cit = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Pages: "); int pages = Integer.parseInt(sc.nextLine());
            System.out.print("Enter DOI: "); String doi = sc.nextLine();
            
            ResearchPaper paper = new ResearchPaper(title, null, cit, "University Journal", pages, new java.util.Date(), doi);
            rd.addPaper(paper);
            System.out.println("Paper added successfully!");
        } 
        else if (choice.equals("3")) {
            System.out.println("Current H-Index: " + rd.calculateHIndex());
        } 
        else if (choice.equals("4")) break;
    }
}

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
