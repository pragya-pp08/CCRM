// ReportService.java
package edu.ccrm.service;

import edu.ccrm.domain.Student;
import edu.ccrm.domain.Course;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {
    private StudentService studentService;
    private CourseService courseService;

    public ReportService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // 1. Top Students by GPA
    public void displayTopStudents(int limit) {
        System.out.println("\n=== TOP " + limit + " STUDENTS BY GPA ===");
        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        students.stream()
                .filter(Student::isActive)
                .sorted((s1, s2) -> Double.compare(s2.calculateGPA(), s1.calculateGPA()))
                .limit(limit)
                .forEach(s -> System.out.printf("🏆 %s | GPA: %.2f%n", s.getFullName(), s.calculateGPA()));
    }

    // 2. GPA Distribution
    public void displayGPADistribution() {
        System.out.println("\n=== GPA DISTRIBUTION ===");
        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        Map<String, Long> distribution = students.stream()
                .filter(Student::isActive)
                .collect(Collectors.groupingBy(
                        student -> {
                            double gpa = student.calculateGPA();
                            if (gpa >= 9.0) return "Excellent (9.0+)";
                            else if (gpa >= 8.0) return "Very Good (8.0-8.9)";
                            else if (gpa >= 7.0) return "Good (7.0-7.9)";
                            else if (gpa >= 6.0) return "Average (6.0-6.9)";
                            else return "Needs Improvement (<6.0)";
                        },
                        Collectors.counting()
                ));

        distribution.forEach((category, count) ->
                System.out.printf("📊 %-25s: %d students%n", category, count));
    }

    // 3. Department Statistics
    public void displayDepartmentStatistics() {
        System.out.println("\n=== DEPARTMENT STATISTICS ===");
        List<Course> courses = courseService.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        Map<String, Long> deptStats = courses.stream()
                .filter(Course::isActive)
                .collect(Collectors.groupingBy(
                        Course::getDepartment,
                        Collectors.counting()
                ));

        deptStats.forEach((dept, count) ->
                System.out.printf("🏛️  %-20s: %d courses%n", dept, count));
    }

    // 4. Instructor Workload
    public void displayInstructorWorkload() {
        System.out.println("\n=== INSTRUCTOR WORKLOAD ===");
        List<Course> courses = courseService.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        Map<String, Long> workload = courses.stream()
                .filter(Course::isActive)
                .collect(Collectors.groupingBy(
                        Course::getInstructor,
                        Collectors.counting()
                ));

        workload.forEach((instructor, count) ->
                System.out.printf("👨‍🏫 %-20s: %d courses%n", instructor, count));
    }

    // 5. Students with No Courses
    public void displayStudentsWithNoCourses() {
        System.out.println("\n=== STUDENTS WITH NO COURSES ===");
        List<Student> students = studentService.getAllStudents();

        List<Student> studentsWithNoCourses = students.stream()
                .filter(Student::isActive)
                .filter(s -> s.getEnrollments().isEmpty())
                .collect(Collectors.toList());

        if (studentsWithNoCourses.isEmpty()) {
            System.out.println("✅ All active students are enrolled in courses!");
        } else {
            studentsWithNoCourses.forEach(s ->
                    System.out.printf("📝 %s (ID: %s)%n", s.getFullName(), s.getId()));
        }
    }

    // 6. Courses by Credits
    public void displayCoursesByCredits() {
        System.out.println("\n=== COURSES BY CREDITS (Highest to Lowest) ===");
        List<Course> courses = courseService.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        courses.stream()
                .filter(Course::isActive)
                .sorted((c1, c2) -> Integer.compare(c2.getCredits(), c1.getCredits()))
                .forEach(c -> System.out.printf("📚 %s | %d credits | %s%n",
                        c.getTitle(), c.getCredits(), c.getInstructor()));
    }
}
