// Student.java
package edu.ccrm.domain;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String regNo;
    private boolean active;
    private List<Enrollment> enrollments;

    public Student(String id, String regNo, String fullName, String email) {
        super(id, fullName, email);

        if (regNo == null || regNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Registration number cannot be null or empty");
        }

        this.regNo = regNo;
        this.active = true;
        this.enrollments = new ArrayList<>();
    }

    public void enrollInCourse(Course course, Semester semester) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (semester == null) {
            throw new IllegalArgumentException("Semester cannot be null");
        }

        // Check if already enrolled in the same course and semester
        boolean alreadyEnrolled = enrollments.stream()
                .anyMatch(e -> e.getCourse().equals(course) && e.getSemester() == semester);

        if (alreadyEnrolled) {
            System.out.println("Student is already enrolled in " + course.getTitle() + " for " + semester.getDisplayName());
            return;
        }

        // Create new enrollment and add to list
        Enrollment newEnrollment = new Enrollment(this, course, semester);
        enrollments.add(newEnrollment);
        System.out.println("Successfully enrolled in " + course.getTitle() + " for " + semester.getDisplayName());
    }

    public void unenrollFromCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }

        boolean removed = enrollments.removeIf(e -> e.getCourse().equals(course));
        if (removed) {
            System.out.println("Successfully unenrolled from " + course.getTitle());
        } else {
            System.out.println("Not enrolled in " + course.getTitle());
        }
    }

    public void assignGrade(Course course, Grade grade) {
        if (course == null || grade == null) {
            throw new IllegalArgumentException("Course and grade cannot be null");
        }

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourse().equals(course)) {
                enrollment.setGrade(grade);
                System.out.println("Grade " + grade + " assigned for " + course.getTitle());
                return;
            }
        }
        System.out.println("Student not enrolled in " + course.getTitle());
    }

    public void assignGrade(Course course, double score) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourse().equals(course)) {
                enrollment.assignGrade(score);
                System.out.println("Grade assigned for " + course.getTitle() + " based on score: " + score);
                return;
            }
        }
        System.out.println("Student not enrolled in " + course.getTitle());
    }

    public double calculateGPA() {
        if (enrollments.isEmpty()) {
            return 0.0;
        }

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (Enrollment e : enrollments) {
            if (e.isGraded()) {
                totalPoints += e.getGradePoints() * e.getCourse().getCredits();
                totalCredits += e.getCourse().getCredits();
            }
        }

        return totalCredits > 0 ? totalPoints / totalCredits : 0.0;
    }

    public void printTranscript() {
        System.out.println("\n=== Academic Transcript ===");
        System.out.println("Student: " + getFullName());
        System.out.println("ID: " + getId() + ", Reg No: " + regNo);
        System.out.println("Overall GPA: " + String.format("%.2f", calculateGPA()));
        System.out.println("\nCourse Grades:");
        System.out.println("----------------------------------------");

        if (enrollments.isEmpty()) {
            System.out.println("No courses enrolled.");
        } else {
            for (Enrollment enrollment : enrollments) {
                System.out.printf("%-20s | %-8s | %s%n",
                        enrollment.getCourse().getTitle(),
                        enrollment.getSemester().getDisplayName(),
                        enrollment.isGraded() ? enrollment.getGrade() : "Not Graded");
            }
        }
        System.out.println("----------------------------------------");
    }

    @Override
    public void displayProfile() {
        System.out.println("\n=== Student Profile ===");
        System.out.println("ID: " + getId());
        System.out.println("Registration Number: " + regNo);
        System.out.println("Name: " + getFullName());
        System.out.println("Email: " + getEmail());
        System.out.println("Status: " + (active ? "Active" : "Inactive"));
        System.out.println("GPA: " + String.format("%.2f", calculateGPA()));
        System.out.println("Courses Enrolled: " + enrollments.size());
    }

    // Getters and setters
    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        if (regNo == null || regNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Registration number cannot be null or empty");
        }
        this.regNo = regNo;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public List<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments); // Return copy for encapsulation
    }

    @Override
    public String toString() {
        return String.format("Student[ID: %s, RegNo: %s, Name: %s, Email: %s, Active: %s, GPA: %.2f]",
                getId(), regNo, getFullName(), getEmail(), active, calculateGPA());
    }
}
