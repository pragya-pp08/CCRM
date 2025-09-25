// StudentService.java
package edu.ccrm.service;

import edu.ccrm.domain.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public Optional<Student> findStudentById(String id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public void deactivateStudent(String id) {
        findStudentById(id).ifPresent(s -> s.setActive(false));
    }

    public void updateStudentEmail(String id, String newEmail) {
        findStudentById(id).ifPresent(s -> s.setEmail(newEmail));
    }
}