package com.training.studentmanagementsystem.service;

import com.training.studentmanagementsystem.component.NotificationComponent;
import com.training.studentmanagementsystem.model.Student;
import com.training.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service Layer - Decisive Layer
 * @Service class handles business rules
 * Basically, a Service Class handles business logic or decisive logics.
 * Here, StudentService deals with data validation, and safe operations.
 */
@Service
public class StudentService {

    // Dependencies
    private final StudentRepository studentRepository;
    private final NotificationComponent notificationComponent;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository,
                          NotificationComponent notificationComponent) {
        this.studentRepository = studentRepository;
        this.notificationComponent = notificationComponent;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Find student by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }

    // Create a new student with validations
    public Student createStudent(Student student) {

        // Student Validation
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new RuntimeException("Student name is required");
        }

        if (student.getEmail() == null || student.getEmail().trim().isEmpty()) {
            throw new RuntimeException("Student email is required");
        }

        if (!student.getEmail().contains("@")) {
            throw new RuntimeException("Invalid email format");
        }

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists: " + student.getEmail());
        }

        if (student.getCourse() == null || student.getCourse().trim().isEmpty()) {
            throw new RuntimeException("Course is required");
        }

        // Save student to memory
        Student savedStudent = studentRepository.save(student);

        // Send notification
        notificationComponent.notifyStudentCreated(savedStudent.getName(), savedStudent.getCourse());

        return savedStudent;
    }

    // Delete a student
    public String deleteStudent(Long id) {
        // If student exists or not.
        getStudentById(id);

        // Delete the student
        studentRepository.deleteById(id);

        // Send notification
        notificationComponent.notifyStudentDeleted(id);

        return "Student with ID " + id + " deleted successfully";
    }
}
