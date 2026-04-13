package com.training.studentmanagementsystem.repository;

import com.training.studentmanagementsystem.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository Layer
 * This class stores and manages student data
 * Repository and Model work hand-in-hand.
 * Now, Model gives a format or template to the data, Repository gives a space or storage
 * to store the data. The data will be stored here.
 * In here, the studentList is an array with all the Student Class Objects.
 */
@Repository
public class StudentRepository {

    // Database stored in the memory. Basically, a list containing all the student records.
    private final List<Student> studentList = new ArrayList<>();

    // Counter to give each student a unique ID. Kinda similar to Telegram IDs.
    private Long nextId = 1L;

    // Sample records to store.
    public StudentRepository() {
        studentList.add(new Student(nextId++, "Rahul Sharma", "rahul@email.com", "Computer Science", 20, "A"));
        studentList.add(new Student(nextId++, "Priya Patel", "priya@email.com", "Electronics", 21, "A+"));
        studentList.add(new Student(nextId++, "Amit Kumar", "amit@email.com", "Mechanical", 22, "B+"));
        studentList.add(new Student(nextId++, "Sneha Reddy", "sneha@email.com", "Computer Science", 19, "A"));
    }

    // Fetching ALL students records.
    public List<Student> findAll() {
        return new ArrayList<>(studentList);
    }

    // Search student by its ID.
    public Optional<Student> findById(Long id) {
        for (Student student : studentList) {
            if (student.getId().equals(id)) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    // Creating a new student record.
    public Student save(Student student) {
        student.setId(nextId++);
        studentList.add(student);
        return student;
    }

    // Checking if an email already exists.
    public boolean existsByEmail(String email) {
        for (Student student : studentList) {
            if (student.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

    // Delete a student by its ID.
    public boolean deleteById(Long id) {
        return studentList.removeIf(student -> student.getId().equals(id));
    }
}