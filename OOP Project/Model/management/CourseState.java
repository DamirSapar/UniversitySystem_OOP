package management;

import java.io.*;
import java.util.*;

import academic.Course;
import users.Student;

/**
 * Interface representing the State pattern for Course registration and lifecycle.
 * Defines the behavior for adding courses and registering students based on 
 * the current phase (e.g., Open, Closed, or Started).
 */
import java.io.Serializable;

public interface CourseState extends Serializable {
    void addCourse(Course course);
    boolean registerStudent(Course course, Student s);
    String getStateName();
}
