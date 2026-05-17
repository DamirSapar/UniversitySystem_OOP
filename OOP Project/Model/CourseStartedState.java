
import java.io.*;
import java.util.*;

/**
 * 
 */
public class CourseStartedState implements CourseState {
    private static final long serialVersionUID = 1L;

    @Override
    public void addCourse(Course course) {
        UniversityDatabase.getInstance().addCourse(course);
    }

    @Override
    public boolean registerStudent(Course course, Student s) {
        System.out.println("Course has already started. Registration is not possible.");
        return false;
    }

    @Override
    public String getStateName() { return "COURSE_STARTED"; }
}
