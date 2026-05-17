package academic;

import java.io.*;
import java.io.Serializable;
import java.util.*;

import management.CourseState;
import management.File;
import management.RegistrationOpenState;
import users.Student;
import users.Teacher;

/**
 * Represents an academic course within the university.
 * Manages registration logic with a strict 21-credit limit per student.
 * Supports multiple instructors per course as per project requirements.
 * Integrates with the State pattern to handle open/closed registration periods.
 */
public class Course implements Serializable {
    private static final long serialVersionUID = 1L;

    private String courseCode;
    private String courseName;
    private int credits;
    private CourseState currentState;
    private List<Teacher> instructors = new ArrayList<>();
    private List<Student> students = new ArrayList<>();
    private File syllabus;

    public Course() {
        this.currentState = new RegistrationOpenState();
    }

    public Course(String courseCode, String courseName, int credits) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.currentState = new RegistrationOpenState();
    }
    /**
     * Registers a student for the course based on the current registration state.
     * @param s The student to register.
     * @return true if registration is successful, false otherwise.
     */
    public boolean register(Student s) {
        return currentState.registerStudent(this, s);
    }

    public void addInstructor(Teacher t) {
        if (t != null && !instructors.contains(t)) {
            instructors.add(t);
            t.addCourse(this);
        }
    }

    public void getStatistics() {
        System.out.println("Course: " + courseCode + " - " + courseName);
        System.out.println("Credits: " + credits);
        System.out.println("Students: " + students.size());
        System.out.println("State: " + currentState.getStateName());
    }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    public CourseState getCurrentState() { return currentState; }
    public void setCurrentState(CourseState currentState) { this.currentState = currentState; }
    public List<Teacher> getInstructors() { return instructors; }
    public List<Student> getStudents() { return students; }
    public File getSyllabus() { return syllabus; }
    public void setSyllabus(File syllabus) { this.syllabus = syllabus; }

    @Override
    public String toString() {
        return String.format("%s - %s (%d credits, %s, students=%d)", courseCode, courseName, credits, currentState.getStateName(), students.size());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return Objects.equals(courseCode, course.courseCode);
    }

    @Override
    public int hashCode() { return Objects.hash(courseCode); }
}
