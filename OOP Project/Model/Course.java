
import java.io.*;
import java.util.*;

/**
 * 
 */
public class Course {

    /**
     * Default constructor
     */
    public Course() {
    }

    /**
     * 
     */
    public String courseCode;

    /**
     * 
     */
    public String courseName;

    /**
     * 
     */
    public int credits;

    /**
     * 
     */
    public CourseState currentState;

    /**
     * 
     */
public List<Teacher> instructors = new ArrayList<>();
public List<Student> students = new ArrayList<>();

    /**
     * 
     */
    public File syllabus;








    /**
     * @param t
     */
    public void addInstructor(Teacher t) {
        // TODO implement here
    }

    /**
     * 
     */
    public void getStatistics() {
        // TODO implement here
    }

}