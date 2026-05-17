package academic;

import java.io.*;
import java.util.*;

/**
 * Represents the academic performance of a student in a course.
 * Stores points for the first attestation, second attestation, and final exam.
 * Provides methods to calculate total score, alphabetical grade, and GPA.
 * * According to project requirements: Mark consists of 1st, 2nd attestation, and final.
 */
import java.io.Serializable;
import java.util.Locale;

public class Mark implements Serializable {
    private static final long serialVersionUID = 1L;

    private double firstAttestation;
    private double secondAttestation;
    private double finalExam;

    public Mark() {}

    public Mark(double firstAttestation, double secondAttestation, double finalExam) {
        this.firstAttestation = firstAttestation;
        this.secondAttestation = secondAttestation;
        this.finalExam = finalExam;
    }

    public double calculateTotal() {
        return firstAttestation + secondAttestation + finalExam;
    }

    public String toAlphabetical() {
        double total = calculateTotal();
        if (total >= 95) return "A";
        if (total >= 90) return "A-";
        if (total >= 85) return "B+";
        if (total >= 80) return "B";
        if (total >= 75) return "B-";
        if (total >= 70) return "C+";
        if (total >= 65) return "C";
        if (total >= 60) return "C-";
        if (total >= 55) return "D+";
        if (total >= 50) return "D";
        return "F";
    }

    public double getGPA() {
        switch (toAlphabetical()) {
            case "A": return 4.0;
            case "A-": return 3.67;
            case "B+": return 3.33;
            case "B": return 3.0;
            case "B-": return 2.67;
            case "C+": return 2.33;
            case "C": return 2.0;
            case "C-": return 1.67;
            case "D+": return 1.33;
            case "D": return 1.0;
            default: return 0.0;
        }
    }

    public double getFirstAttestation() { return firstAttestation; }
    public void setFirstAttestation(double firstAttestation) { this.firstAttestation = firstAttestation; }
    public double getSecondAttestation() { return secondAttestation; }
    public void setSecondAttestation(double secondAttestation) { this.secondAttestation = secondAttestation; }
    public double getFinalExam() { return finalExam; }
    public void setFinalExam(double finalExam) { this.finalExam = finalExam; }

    @Override
    public String toString() {
        return String.format(Locale.US, "total=%.1f, grade=%s, gpa=%.2f", calculateTotal(), toAlphabetical(), getGPA());
    }
}
