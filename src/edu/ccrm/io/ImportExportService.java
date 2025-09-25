// ImportExportService.java
package edu.ccrm.io;

import edu.ccrm.domain.Student;
import edu.ccrm.domain.Course;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.CourseService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ImportExportService {
    private StudentService studentService;
    private CourseService courseService;

    public ImportExportService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // Export students to CSV
    public void exportStudentsToCSV(String filename) throws IOException {
        Path filePath = Paths.get(filename);
        StringBuilder csvContent = new StringBuilder();

        // CSV header
        csvContent.append("ID,RegistrationNo,FullName,Email,Status\n");

        // CSV data
        for (Student student : studentService.getAllStudents()) {
            csvContent.append(String.format("%s,%s,%s,%s,%s\n",
                    student.getId(),
                    student.getRegNo(),
                    student.getFullName(),
                    student.getEmail(),
                    student.isActive() ? "Active" : "Inactive"));
        }

        Files.writeString(filePath, csvContent.toString(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("✅ Students exported to: " + filename);
    }

    // Import students from CSV
    public void importStudentsFromCSV(String filename) throws IOException {
        Path filePath = Paths.get(filename);
        if (!Files.exists(filePath)) {
            throw new IOException("File not found: " + filename);
        }

        List<String> lines = Files.readAllLines(filePath);
        int importedCount = 0;

        for (int i = 1; i < lines.size(); i++) { // Skip header
            String line = lines.get(i);
            if (line.trim().isEmpty()) continue;

            String[] fields = line.split(",");
            if (fields.length >= 4) {
                try {
                    Student student = new Student(
                            fields[0].trim(), // ID
                            fields[1].trim(), // RegNo
                            fields[2].trim(), // FullName
                            fields[3].trim()  // Email
                    );

                    if (fields.length > 4 && fields[4].equalsIgnoreCase("Inactive")) {
                        student.setActive(false);
                    }

                    studentService.addStudent(student);
                    importedCount++;
                } catch (Exception e) {
                    System.out.println("❌ Error importing student from line: " + line);
                }
            }
        }
        System.out.println("✅ " + importedCount + " students imported from: " + filename);
    }

    // Export courses to CSV
    public void exportCoursesToCSV(String filename) throws IOException {
        Path filePath = Paths.get(filename);
        StringBuilder csvContent = new StringBuilder();

        // CSV header
        csvContent.append("Code,Title,Credits,Instructor,Semester,Department,Status\n");

        // CSV data
        for (Course course : courseService.getAllCourses()) {
            csvContent.append(String.format("%s,%s,%d,%s,%s,%s,%s\n",
                    course.getCode(),
                    course.getTitle(),
                    course.getCredits(),
                    course.getInstructor(),
                    course.getSemester().name(),
                    course.getDepartment(),
                    course.isActive() ? "Active" : "Inactive"));
        }

        Files.writeString(filePath, csvContent.toString(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("✅ Courses exported to: " + filename);
    }

    // Import courses from CSV
    public void importCoursesFromCSV(String filename) throws IOException {
        Path filePath = Paths.get(filename);
        if (!Files.exists(filePath)) {
            throw new IOException("File not found: " + filename);
        }

        List<String> lines = Files.readAllLines(filePath);
        int importedCount = 0;

        for (int i = 1; i < lines.size(); i++) { // Skip header
            String line = lines.get(i);
            if (line.trim().isEmpty()) continue;

            String[] fields = line.split(",");
            if (fields.length >= 6) {
                try {
                    Course course = new Course.Builder()
                            .setCode(fields[0].trim())
                            .setTitle(fields[1].trim())
                            .setCredits(Integer.parseInt(fields[2].trim()))
                            .setInstructor(fields[3].trim())
                            .setSemester(edu.ccrm.domain.Semester.valueOf(fields[4].trim().toUpperCase()))
                            .setDepartment(fields[5].trim())
                            .build();

                    if (fields.length > 6 && fields[6].equalsIgnoreCase("Inactive")) {
                        course.setActive(false);
                    }

                    courseService.addCourse(course);
                    importedCount++;
                } catch (Exception e) {
                    System.out.println("❌ Error importing course from line: " + line + " - " + e.getMessage());
                }
            }
        }
        System.out.println("✅ " + importedCount + " courses imported from: " + filename);
    }
}