package management;

import java.io.*;
import java.util.*;

import academic.Course;
import users.Student;

/**
 * Part of the State pattern implementation.
 * Prevents further student registration once the registration period has ended.
 */
public class RegistrationClosedState implements CourseState {
    private static final long serialVersionUID = 1L;

    @Override
    public void addCourse(Course course) {
        UniversityDatabase.getInstance().addCourse(course);
    }

    @Override
    public boolean registerStudent(Course course, Student s) {
        System.out.println("Registration is closed for this course.");
        return false;
    }

    @Override
    public String getStateName() { return "REGISTRATION_CLOSED"; }
}
