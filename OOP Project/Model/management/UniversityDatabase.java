package management;
import java.io.*;
import java.util.*;

/**
 * Core database class that manages all system data including users, courses, and logs.
 * Implements the Singleton pattern to ensure only one instance of the database exists.
 * Provides data persistence through Java Serialization.
 */

import academic.Course;
import research.ResearchProject;
import research.ResearcherDecorator;
import users.User;

public class UniversityDatabase implements Serializable {
    private static final long serialVersionUID = 1L;
    private static UniversityDatabase instance;

    private List<User> users = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<String> logs = new ArrayList<>();
    private List<News> news = new ArrayList<>();
    private List<ResearcherDecorator> researchers = new ArrayList<>();
    private List<ResearchProject> researchProjects = new ArrayList<>();

    private UniversityDatabase() {}

    /**
     * Provides global access to the single instance of the UniversityDatabase.
     * @return The unique instance of UniversityDatabase.
     */
    public static synchronized UniversityDatabase getInstance() {
        if (instance == null) instance = new UniversityDatabase();
        return instance;
    }


    public void addUser(User user) {
        if (user == null) return;
        
        if (!users.contains(user)) {
            users.add(user);
        }
        
        if (user instanceof ResearcherDecorator) {
            if (!researchers.contains((ResearcherDecorator)user)) {
                researchers.add((ResearcherDecorator)user);
            }
        }
    }

    public void addCourse(Course course) {
        if (course != null && !courses.contains(course)) courses.add(course);
    }

    public void addNews(News item) {
        if (item != null && !news.contains(item)) news.add(item);
    }

    public void addResearcher(ResearcherDecorator researcher) {
        if (researcher != null && !researchers.contains(researcher)) researchers.add(researcher);
    }

    public void addResearchProject(ResearchProject project) {
        if (project != null && !researchProjects.contains(project)) researchProjects.add(project);
    }

    public void addLog(String action) {
        logs.add("[" + new Date() + "] " + action);
    }

    public User getUserById(String id) {
        for (User u : users) {
            if (Objects.equals(u.getId(), id)) return u;
        }
        return null;
    }

    public Course getCourseByCode(String code) {
        for (Course c : courses) {
            if (Objects.equals(c.getCourseCode(), code)) return c;
        }
        return null;
    }

    public ResearcherDecorator getMostCitedResearcherOfYear(int year) {
        ResearcherDecorator best = null;
        int max = -1;
        for (ResearcherDecorator r : researchers) {
            int citations = r.getCitationsForYear(year);
            if (citations > max) {
                max = citations;
                best = r;
            }
        }
        return best;
    }

    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("university_data.ser"))) {
            oos.writeObject(this);
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    public static void load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("university_data.ser"))) {
            instance = (UniversityDatabase) ois.readObject();
            instance.addLog("System data loaded.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No previous data found. Starting fresh.");
            instance = getInstance();
        }
    }

    public List<User> getUsers() { return users; }
    public List<Course> getCourses() { return courses; }
    public List<String> getLogs() { return logs; }
    public List<News> getNews() { return news; }
    public List<ResearcherDecorator> getResearchers() { return researchers; }
    public List<ResearchProject> getResearchProjects() { return researchProjects; }
}
