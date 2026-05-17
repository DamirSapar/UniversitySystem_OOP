package management;

import java.io.*;
import java.util.*;

import academic.Course;
import users.Student;

/**
 * Part of the State pattern implementation.
 * Allows students to register for courses while the registration period is active.
 */
public class RegistrationOpenState implements CourseState {
    private static final long serialVersionUID = 1L;

    @Override
    public void addCourse(Course course) {
        UniversityDatabase.getInstance().addCourse(course);
    }

    @Override
    public boolean registerStudent(Course course, Student s) {
        if (course == null || s == null) return false;
        if (course.getStudents().contains(s)) {
            System.out.println("Student is already registered for this course.");
            return false;
        }
        if (s.getCredits() + course.getCredits() > 21) {
            System.out.println("Registration denied: credit limit is 21.");
            return false;
        }
        course.getStudents().add(s);
        s.addCredits(course.getCredits());
        System.out.println("Registration successful: " + s.getId() + " -> " + course.getCourseCode());
        return true;
    }

    @Override
    public String getStateName() { return "REGISTRATION_OPEN"; }
}
