package users;

import java.io.*;
import java.util.*;

import academic.Course;
import academic.Mark;
import management.UniversityDatabase;
import research.ResearcherDecorator;
import utils.Console;
import utils.TeacherTitle;
import utils.Urgency;

public class Teacher extends Employee {
    private static final long serialVersionUID = 1L;

    private TeacherTitle title = TeacherTitle.TUTOR;
    private List<Course> courses = new ArrayList<>();
    private List<Integer> ratings = new ArrayList<>();

    public Teacher() { super(); }

    public Teacher(String id, String password, String firstName, String lastName, String email) {
        super(id, password, firstName, lastName, email);
    }

    public Teacher(String id, String password, String firstName, String lastName, String email, TeacherTitle title) {
        super(id, password, firstName, lastName, email);
        this.title = title;
    }

    public void putMark(Student s, Course c, Mark m) {
        if (s == null || c == null || m == null) {
            System.out.println("Student, course or mark is missing.");
            return;
        }
        if (!c.getStudents().contains(s)) {
            System.out.println("This student is not registered for this course.");
            return;
        }
        s.getTranscript().addEntry(c, m);
        s.setGpa(s.getTranscript().calculateGpa());
        UniversityDatabase.getInstance().addLog("Teacher " + getId() + " put mark for student " + s.getId() + " in " + c.getCourseCode());
    }

    public void sendComplaint(Student s, Urgency level) {
        if (s == null) return;
        s.update("Complaint from teacher " + getUsername() + ". Urgency: " + level);
        UniversityDatabase.getInstance().addLog("Complaint sent about student " + s.getId());
    }

    public void viewCourses() {
        if (courses.isEmpty()) System.out.println("No assigned courses.");
        else for (Course c : courses) System.out.println(c);
    }

    public void viewStudents(Course c) {
        if (c == null) return;
        for (Student s : c.getStudents()) System.out.println(s);
    }

    public void addCourse(Course c) {
        if (c != null && !courses.contains(c)) courses.add(c);
    }

    public void addRating(int score) { ratings.add(score); }

    public double getAverageRating() {
        if (ratings.isEmpty()) return 0;
        int sum = 0;
        for (int r : ratings) sum += r;
        return (double) sum / ratings.size();
    }

    public List<Course> getCourses() { return courses; }
    public List<Integer> getRatings() { return ratings; }
    public TeacherTitle getTitle() { return title; }
    public void setTitle(TeacherTitle title) { this.title = title; }

@Override
    public void showMenu() {
        Scanner sc = Console.SCANNER;
        while (true) {
            System.out.println("\n--- Teacher Menu ---");
            System.out.println("1. View my courses");
            System.out.println("2. View students in course");
            System.out.println("3. Put mark");
            System.out.println("4. View notifications");
            System.out.println("6. View research papers");
            
            boolean isAlwaysResearcher = (this.getTitle() == TeacherTitle.PROFESSOR);
            System.out.println("R. Research Menu");
            // -------------------
            
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                viewCourses();
            } else if (choice.equals("2")) {
                System.out.print("Course code: ");
                viewStudents(UniversityDatabase.getInstance().getCourseByCode(sc.nextLine().trim()));
            } else if (choice.equals("3")) {
                System.out.print("Student ID: ");
                User u = UniversityDatabase.getInstance().getUserById(sc.nextLine().trim());
                if (!(u instanceof Student)) {
                    System.out.println("Student not found.");
                    continue;
                }
                System.out.print("Course code: ");
                Course c = UniversityDatabase.getInstance().getCourseByCode(sc.nextLine().trim());
                System.out.print("First attestation: "); double a1 = Double.parseDouble(sc.nextLine());
                System.out.print("Second attestation: "); double a2 = Double.parseDouble(sc.nextLine());
                System.out.print("Final exam: "); double f = Double.parseDouble(sc.nextLine());
                putMark((Student) u, c, new Mark(a1, a2, f));
            } else if (choice.equals("4")) {
                viewNotifications();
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
            else if (choice.equals("5")) {
                UniversityDatabase.getInstance().save();
                break;
            }
            } 
            
            } else if (choice.equals("6")) {
                try {
                    if (!(this instanceof ResearcherDecorator)) {
                        throw new NotAResearcherException();
                    }
                    ResearcherDecorator researcher = (ResearcherDecorator) this;
                    if (researcher.papers.isEmpty()) {
                        System.out.println("No papers found.");
                        continue;
                    }
                    System.out.println("Sort by:");
                    System.out.println("1. Citations (descending)");
                    System.out.println("2. Date (descending)");
                    System.out.println("3. Length/Pages (descending)");
                    System.out.print("Choice: ");
                    String sortChoice = sc.nextLine();
            
                    if (sortChoice.equals("1")) {
                        researcher.printPapers(new CitationComparator());
                    } else if (sortChoice.equals("2")) {
                        researcher.printPapers(new DateComparator());
                    } else if (sortChoice.equals("3")) {
                        researcher.printPapers(new LengthComparator());
                    } else {
                        System.out.println("Invalid choice.");
                    }
                } catch (NotAResearcherException e) {
                    System.out.println(e.getMessage());
                    continue;
                }
            }
        }
    }

    @Override
    public String getRoleInfo() { return "Teacher: " + title + ", rating " + String.format(Locale.US, "%.2f", getAverageRating()); }
}
