package users;

import java.io.*;
import java.util.*;

import academic.Course;
import academic.Transcript;
import management.NewsManager;
import management.UniversityDatabase;
import research.ResearcherDecorator;
import utils.Console;
import utils.LowHIndexException;

/**
 * Represents a university student with specific academic attributes.
 * Handles degree levels (Bachelor, Master, PhD) and tracking of failed credits.
 * For 4th-year students, it manages the association with a Research Supervisor.
 */
public class Student extends User {
    private static final long serialVersionUID = 1L;

    private double gpa;
    private int credits;
    private int failCount;
    private int yearOfStudy = 1;
    private Transcript transcript = new Transcript();
    private ResearcherDecorator supervisor;

    public Student() { super(); }

    public Student(String id, String password, String firstName, String lastName, String email) {
        super(id, password, firstName, lastName, email);
    }

    public boolean registerForCourse(Course c) {
        if (c == null) {
            System.out.println("Course not found.");
            return false;
        }
        boolean registered = c.register(this);
        if (registered) {
            transcript.addEntry(c, null);
            UniversityDatabase.getInstance().addLog("Student " + getId() + " registered for " + c.getCourseCode());
        }
        return registered;
    }

    public void viewMarks() {
        System.out.println(transcript);
    }

    public void rateTeacher(Teacher t, int score) {
        if (t == null) {
            System.out.println("Teacher not found.");
            return;
        }
        if (score < 1 || score > 5) {
            System.out.println("Rating should be from 1 to 5.");
            return;
        }
        t.addRating(score);
        UniversityDatabase.getInstance().addLog("Student " + getId() + " rated teacher " + t.getId() + " as " + score);
    }

    public void setSupervisor(ResearcherDecorator r) {
        if (r == null || r.getHIndex() < 3) {
            throw new LowHIndexException("Supervisor must be a researcher with H-index at least 3.");
        }
        this.supervisor = r;
    }

    public void viewTranscript() {
        System.out.println(transcript);
    }

    public Transcript getTranscript() { return transcript; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public int getCredits() { return credits; }
    public void addCredits(int value) { this.credits += value; }
    public int getFailCount() { return failCount; }
    public void setFailCount(int failCount) { this.failCount = failCount; }
    public int getYearOfStudy() { return yearOfStudy; }
    public void setYearOfStudy(int yearOfStudy) { this.yearOfStudy = yearOfStudy; }
    public ResearcherDecorator getSupervisor() { return supervisor; }

@Override
public void showMenu() {
    Scanner sc = Console.SCANNER;
    while (true) {
        System.out.println("\n--- Student Menu ---");
        System.out.println("1. View courses");
        System.out.println("2. Register for course");
        System.out.println("3. View transcript");
        System.out.println("4. View news");
        System.out.println("5. View notifications");
        System.out.println("6. Subscribe to news");
        
        System.out.println("R. Research Menu (Become/Open)");
        if (this.getYearOfStudy() == 4) {
            System.out.println("S. Choose Research Supervisor");
        }
        
        System.out.println("7. Exit");
        System.out.print("Choice: ");
        String choice = sc.nextLine().trim();

        if (choice.equals("1")) {
            for (Course c : UniversityDatabase.getInstance().getCourses()) System.out.println(c);
        } else if (choice.equals("2")) {
            System.out.print("Enter course code: ");
            Course c = UniversityDatabase.getInstance().getCourseByCode(sc.nextLine().trim());
            registerForCourse(c);
        } else if (choice.equals("3")) {
            viewTranscript();
        } else if (choice.equals("4")) {
            System.out.println(viewNews());
        } else if (choice.equals("5")) {
            viewNotifications();
        } else if (choice.equals("6")) {
            NewsManager.getInstance().subscribe(this);
            System.out.println("Subscribed.");
        } 
        else if (choice.equalsIgnoreCase("R")) {
            User actualUser = UniversityDatabase.getInstance().getUserById(this.getId());
            ResearcherDecorator rd;
            
            if (actualUser instanceof ResearcherDecorator) {
                rd = (ResearcherDecorator) actualUser;
            } else {
                rd = new ResearcherDecorator(this);
                UniversityDatabase.getInstance().getUsers().remove(this);
                UniversityDatabase.getInstance().getUsers().add(rd);
            }
            handleResearchMenu(rd); 
        } 
        else if (choice.equalsIgnoreCase("S") && this.getYearOfStudy() == 4) {
            System.out.print("Enter Supervisor ID: ");
            User u = UniversityDatabase.getInstance().getUserById(sc.nextLine().trim());
            
            if (u instanceof ResearcherDecorator) {
                try {
                    this.setSupervisor((ResearcherDecorator) u);
                    System.out.println("Supervisor assigned successfully!");
                } catch (LowHIndexException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else {
                System.out.println("Error: Selected user is not a researcher.");
            }
        }
        else if (choice.equals("7")) {
            UniversityDatabase.getInstance().save(); 
            break;
        }
    }
}

    @Override
    public String getRoleInfo() { return "Student, year " + yearOfStudy + ", credits " + credits; }
}
