package management;

import java.io.*;
import java.util.*;

import academic.Course;
import users.Student;

/**
 * Concrete implementation of the CourseState.
 * Represents the phase where the course has already begun.
 * Prevents new student registrations to maintain academic consistency.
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
