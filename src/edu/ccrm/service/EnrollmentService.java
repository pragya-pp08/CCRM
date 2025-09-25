// Update EnrollmentService.java with business rules
package edu.ccrm.service;

import edu.ccrm.domain.*;
import edu.ccrm.exceptions.MaxCreditLimitExceededException;
import edu.ccrm.config.Constants;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.stream.Collectors;

public class EnrollmentService {
    private List<Enrollment> enrollments = new ArrayList<>();
    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public boolean enrollStudent(String studentId, String courseCode, Semester semester) {
        Optional<Student> studentOpt = studentService.findStudentById(studentId);
        Optional<Course> courseOpt = courseService.findCourseByCode(courseCode);

        if (studentOpt.isEmpty() || courseOpt.isEmpty()) {
            System.out.println("❌ Student or course not found");
            return false;
        }

        Student student = studentOpt.get();
        Course course = courseOpt.get();

        // Business Rule 1: Check if already enrolled
        boolean alreadyEnrolled = enrollments.stream()
                .anyMatch(e -> e.getStudent().getId().equals(studentId)
                        && e.getCourse().getCode().equals(courseCode)
                        && e.getSemester() == semester);

        if (alreadyEnrolled) {
            System.out.println("❌ Student already enrolled in this course for " + semester.getDisplayName());
            return false;
        }

        // Business Rule 2: Check credit limit
        int currentCredits = getCurrentSemesterCredits(studentId, semester);
        if (currentCredits + course.getCredits() > Constants.MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException(
                    String.format("Credit limit exceeded! Current: %d, Attempting: %d, Max allowed: %d",
                            currentCredits, course.getCredits(), Constants.MAX_CREDITS_PER_SEMESTER)
            );
        }

        // Business Rule 3: Student must be active
        if (!student.isActive()) {
            System.out.println("❌ Cannot enroll inactive student");
            return false;
        }

        // Business Rule 4: Course must be active
        if (!course.isActive()) {
            System.out.println("❌ Cannot enroll in inactive course");
            return false;
        }

        // All checks passed - create enrollment
        Enrollment enrollment = new Enrollment(student, course, semester);
        enrollments.add(enrollment);
        student.enrollInCourse(course, semester);

        System.out.println("✅ Enrollment successful! Total credits this semester: " +
                (currentCredits + course.getCredits()));
        return true;
    }

    private int getCurrentSemesterCredits(String studentId, Semester semester) {
        return enrollments.stream()
                .filter(e -> e.getStudent().getId().equals(studentId) && e.getSemester() == semester)
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();
    }

    public List<Enrollment> getEnrollmentsByStudent(String studentId) {
        return enrollments.stream()
                .filter(e -> e.getStudent().getId().equals(studentId))
                .collect(Collectors.toList());
    }

    public List<Enrollment> getEnrollmentsByCourse(String courseCode) {
        return enrollments.stream()
                .filter(e -> e.getCourse().getCode().equals(courseCode))
                .collect(Collectors.toList());
    }

    public List<Enrollment> getEnrollmentsBySemester(Semester semester) {
        return enrollments.stream()
                .filter(e -> e.getSemester() == semester)
                .collect(Collectors.toList());
    }

    // New method to get enrollment statistics
    public void displayEnrollmentStatistics() {
        System.out.println("\n=== ENROLLMENT STATISTICS ===");
        System.out.println("Total enrollments: " + enrollments.size());

        Map<String, Long> courseEnrollments = enrollments.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getCourse().getTitle(),
                        Collectors.counting()
                ));

        System.out.println("\n📊 Enrollments per course:");
        courseEnrollments.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(entry -> System.out.printf("   %-25s: %d students%n", entry.getKey(), entry.getValue()));
    }
}