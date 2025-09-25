// Enrollment.java
package edu.ccrm.domain;

import java.time.LocalDateTime;

public class Enrollment {
    private Student student;
    private Course course;
    private Semester semester;
    private Grade grade;
    private LocalDateTime enrolledAt;

    // Constructor
    public Enrollment(Student student, Course course, Semester semester) {
        // Validate parameters
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (semester == null) {
            throw new IllegalArgumentException("Semester cannot be null");
        }

        this.student = student;
        this.course = course;
        this.semester = semester;
        this.enrolledAt = LocalDateTime.now();
        this.grade = null; // No grade initially
    }

    // Getters
    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public Semester getSemester() {
        return semester;
    }

    public Grade getGrade() {
        return grade;
    }

    public LocalDateTime getEnrolledAt() {
        return enrolledAt;
    }

    // Setter for grade
    public void setGrade(Grade grade) {
        if (grade == null) {
            throw new IllegalArgumentException("Grade cannot be null");
        }
        this.grade = grade;
    }

    public void assignGrade(double score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
        this.grade = Grade.fromScore(score);
    }

    public boolean isGraded() {
        return grade != null;
    }

    public double getGradePoints() {
        return grade != null ? grade.getPoints() : 0.0;
    }

    @Override
    public String toString() {
        String gradeText = grade != null ? grade.toString() : "Not Graded";
        return String.format("Enrollment[Course: %s, Semester: %s, Grade: %s, Enrolled: %s]",
                course.getTitle(),
                semester.getDisplayName(),
                gradeText,
                enrolledAt.toLocalDate().toString());
    }
}