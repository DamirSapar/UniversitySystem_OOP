package management;

import java.io.*;
import java.util.*;

import academic.Course;
import users.Student;

/**
 * 
 */
import java.io.Serializable;

public interface CourseState extends Serializable {
    void addCourse(Course course);
    boolean registerStudent(Course course, Student s);
    String getStateName();
}
