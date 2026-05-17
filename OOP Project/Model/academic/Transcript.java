package academic;

import java.io.*;
import java.io.Serializable;
import java.util.*;

public class Transcript implements Serializable {
    private static final long serialVersionUID = 1L;

    private Map<Course, Mark> courseGrades = new LinkedHashMap<>();
    private double totalGpa;
    private int totalCredits;

    public Transcript() {}

    public void addEntry(Course c, Mark m) {
        if (c == null) return;
        courseGrades.put(c, m);
        calculateGpa();
    }

    public double calculateGpa() {
        double weighted = 0;
        int credits = 0;
        for (Map.Entry<Course, Mark> entry : courseGrades.entrySet()) {
            Course course = entry.getKey();
            Mark mark = entry.getValue();
            if (mark == null) continue;
            weighted += mark.getGPA() * course.getCredits();
            credits += course.getCredits();
        }
        this.totalCredits = credits;
        this.totalGpa = credits == 0 ? 0 : weighted / credits;
        return totalGpa;
    }

    public Map<Course, Mark> getCourseGrades() { return courseGrades; }
    public double getTotalGpa() { return totalGpa; }
    public int getTotalCredits() { return totalCredits; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("--- Transcript ---\n");
        if (courseGrades.isEmpty()) {
            sb.append("No courses.\n");
        } else {
            for (Map.Entry<Course, Mark> e : courseGrades.entrySet()) {
                sb.append(e.getKey().getCourseCode()).append(" - ")
                  .append(e.getKey().getCourseName()).append(": ")
                  .append(e.getValue() == null ? "no mark yet" : e.getValue())
                  .append("\n");
            }
        }
        sb.append(String.format(Locale.US, "GPA: %.2f, Credits with marks: %d", totalGpa, totalCredits));
        return sb.toString();
    }
}
