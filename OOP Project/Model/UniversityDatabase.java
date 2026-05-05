import java.io.*;
import java.util.*;

public class UniversityDatabase implements Serializable {
    private static UniversityDatabase instance;
    private static final long serialVersionUID = 1L;
    
    private List<User> users = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<String> logs = new ArrayList<>();
    private List<News> news = new ArrayList<>();

    private UniversityDatabase() {}

    public static synchronized UniversityDatabase getInstance() {
        if (instance == null) {
            instance = new UniversityDatabase();
        }
        return instance;
    }

    public void addLog(String action) {
        String timestamp = new Date().toString();
        logs.add("[" + timestamp + "] " + action);
    }

    public List<String> getLogs() {
        return logs;
    }

    public User getUserById(String id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }


    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("university_data.ser"))) {
            oos.writeObject(this);
            addLog("System data saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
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
}