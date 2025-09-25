// CCRMMenu.java (Updated manageCourses and addCourse methods)
package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;

import java.util.Scanner;

public class CCRMMenu {
    private StudentService studentService = new StudentService();
    private CourseService courseService = new CourseService();
    private EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        AppConfig config = AppConfig.getInstance();
        System.out.println("🚀 Campus Course & Records Manager Started");
        System.out.println("Data Path: " + config.getDataFolderPath());

        while (true) {
            printMainMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> manageStudents();
                case 2 -> manageCourses();
                case 3 -> manageEnrollments();
                case 4 -> importExportData();
                case 5 -> backupData();
                case 6 -> generateReports();
                case 0 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n=== CCRM Main Menu ===");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollments");
        System.out.println("4. Import/Export Data");
        System.out.println("5. Backup Data");
        System.out.println("6. Reports");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private void manageStudents() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Update Student Email");
        System.out.println("4. Deactivate Student");
        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> addStudent();
            case 2 -> listStudents();
            case 3 -> updateStudentEmail();
            case 4 -> deactivateStudent();
            default -> System.out.println("Invalid choice.");
        }
    }

    private void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Registration No: ");
        String regNo = scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        Student student = new Student(id, regNo, name, email);
        studentService.addStudent(student);
        System.out.println("✅ Student added successfully!");
    }

    private void listStudents() {
        System.out.println("\n--- All Students ---");
        studentService.getAllStudents().forEach(System.out::println);
    }

    private void updateStudentEmail() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter New Email: ");
        String newEmail = scanner.nextLine();
        studentService.updateStudentEmail(id, newEmail);
        System.out.println("✅ Email updated!");
    }

    private void deactivateStudent() {
        System.out.print("Enter Student ID to deactivate: ");
        String id = scanner.nextLine();
        studentService.deactivateStudent(id);
        System.out.println("✅ Student deactivated!");
    }

    private void manageCourses() {
        System.out.println("\n--- Course Management ---");
        System.out.println("1. Add Course");
        System.out.println("2. List Courses");
        System.out.println("3. Search Courses by Instructor");
        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> addCourse();
            case 2 -> listCourses();
            case 3 -> searchCoursesByInstructor();
            default -> System.out.println("Invalid choice.");
        }
    }

    private void addCourse() {
        try {
            System.out.print("Enter Course Code: ");
            String code = scanner.nextLine();
            System.out.print("Enter Course Title: ");
            String title = scanner.nextLine();
            System.out.print("Enter Credits: ");
            int credits = scanner.nextInt();
            scanner.nextLine(); // consume newline
            System.out.print("Enter Instructor: ");
            String instructor = scanner.nextLine();

            System.out.println("Available Semesters: SPRING, SUMMER, FALL");
            System.out.print("Enter Semester: ");
            String semesterStr = scanner.nextLine().toUpperCase();
            Semester semester = Semester.valueOf(semesterStr);

            System.out.print("Enter Department: ");
            String department = scanner.nextLine();

            Course course = new Course.Builder()
                    .setCode(code)
                    .setTitle(title)
                    .setCredits(credits)
                    .setInstructor(instructor)
                    .setSemester(semester)
                    .setDepartment(department)  // This should work now
                    .build();

            courseService.addCourse(course);
            System.out.println("✅ Course added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Unexpected error: " + e.getMessage());
        }
    }

    private void listCourses() {
        System.out.println("\n--- All Courses ---");
        courseService.getAllCourses().forEach(System.out::println);
    }

    private void searchCoursesByInstructor() {
        System.out.print("Enter Instructor Name: ");
        String instructor = scanner.nextLine();

        System.out.println("\n--- Courses by " + instructor + " ---");
        courseService.getCoursesByInstructor(instructor).forEach(System.out::println);
    }

    private void manageEnrollments() {
        System.out.println("\n--- Enrollment Management ---");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. View Student Enrollments");
        System.out.println("3. Assign Grade to Student");
        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> enrollStudent();
            case 2 -> viewEnrollments();
            case 3 -> assignGrade();
            default -> System.out.println("Invalid choice.");
        }
    }

    private void enrollStudent() {
        try {
            System.out.print("Enter Student ID: ");
            String studentId = scanner.nextLine();
            System.out.print("Enter Course Code: ");
            String courseCode = scanner.nextLine();

            System.out.println("Available Semesters: SPRING, SUMMER, FALL");
            System.out.print("Enter Semester: ");
            String semesterStr = scanner.nextLine().toUpperCase();
            Semester semester = Semester.valueOf(semesterStr);

            boolean success = enrollmentService.enrollStudent(studentId, courseCode, semester);
            if (success) {
                System.out.println("✅ Enrollment successful!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private void viewEnrollments() {
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();

        System.out.println("\n--- Enrollments for Student " + studentId + " ---");
        enrollmentService.getEnrollmentsByStudent(studentId).forEach(System.out::println);
    }

    private void assignGrade() {
        try {
            System.out.print("Enter Student ID: ");
            String studentId = scanner.nextLine();
            System.out.print("Enter Course Code: ");
            String courseCode = scanner.nextLine();
            System.out.print("Enter Score (0-100): ");
            double score = scanner.nextDouble();
            scanner.nextLine();

            // Find student and course
            var studentOpt = studentService.findStudentById(studentId);
            var courseOpt = courseService.findCourseByCode(courseCode);

            if (studentOpt.isPresent() && courseOpt.isPresent()) {
                studentOpt.get().assignGrade(courseOpt.get(), score);
                System.out.println("✅ Grade assigned successfully!");
            } else {
                System.out.println("❌ Student or course not found!");
            }
        } catch (Exception e) {
            System.out.println("❌ Error assigning grade: " + e.getMessage());
        }
    }

    private void importExportData() {
        System.out.println("📁 Import/Export feature coming soon...");
    }

    private void backupData() {
        System.out.println("💾 Backup feature coming soon...");
    }

    // SUPER SIMPLE VERSION - Replace your generateReports method with this:
    private void generateReports() {
        System.out.println("\n=== SIMPLE REPORTS ===");
        System.out.println("1. Student GPA Report");
        System.out.println("2. Course List Report");
        System.out.println("3. System Statistics");
        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> displayStudentGPAReport();
            case 2 -> displayCourseReport();
            case 3 -> displaySystemStats();
            default -> System.out.println("Invalid choice.");
        }
    }

    private void displayStudentGPAReport() {
        System.out.println("\n=== STUDENT GPA REPORT ===");
        studentService.getAllStudents().stream()
                .filter(Student::isActive)
                .sorted((s1, s2) -> Double.compare(s2.calculateGPA(), s1.calculateGPA()))
                .forEach(s -> System.out.printf("%-20s: GPA %.2f%n", s.getFullName(), s.calculateGPA()));
    }

    private void displayCourseReport() {
        System.out.println("\n=== COURSE REPORT ===");
        courseService.getAllCourses().stream()
                .filter(Course::isActive)
                .forEach(c -> System.out.printf("%-25s | %d credits | %s%n",
                        c.getTitle(), c.getCredits(), c.getInstructor()));
    }

    private void displaySystemStats() {
        System.out.println("\n=== SYSTEM STATISTICS ===");
        System.out.println("Total Students: " + studentService.getAllStudents().size());
        System.out.println("Total Courses: " + courseService.getAllCourses().size());
        System.out.println("Active Students: " + studentService.getAllStudents().stream()
                .filter(Student::isActive).count());
    }
}



