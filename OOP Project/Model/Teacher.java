
import java.io.*;
import java.util.*;

/**
 * 
 */
public class Teacher extends Employee {

    /**
     * Default constructor
     */
    public Teacher() {
    }

    /**
     * 
     */
    public TeacherTitle title;

    /**
     * 
     */
    public void courses: List<Course>;

    /**
     * 
     */
    public void ratings: List<Integer>;


    /**
     * @param s 
     * @param c 
     * @param m
     */
    public void putMark(Student s, Course c, Mark m) {
        // TODO implement here
    }

    /**
     * @param s 
     * @param level
     */
    public void sendComplaint(Student s, Urgency level) {
        // TODO implement here
    }

    /**
     * 
     */
    public void viewCourses() {
        // TODO implement here
    }

    /**
     * @param c
     */
    public void viewStudents(Course c) {
        // TODO implement here
    }

}