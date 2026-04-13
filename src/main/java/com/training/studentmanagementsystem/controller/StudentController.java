package com.training.studentmanagementsystem.controller;

import com.training.studentmanagementsystem.model.Student;
import com.training.studentmanagementsystem.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * StudentController - Handles HTTP requests
 *
 * @RestController - REST Operations
 * @RequestMapping("/students") - Root dir /students
 *
 * StudentController is responsible for receiving and sending web responses.
 * CRUD operation requests from the web are received here.
 */
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    // Constructor injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * API 1: GET http://localhost:8080/students
     * Returns list of all students
     * Acts kinda like a home where all the stydents are displayed.
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    /**
     * API 2: GET http://localhost:8080/students/1
     * Returns one student by ID
     *
     * @PathVariable takes the {id} from the URL
     *
     * Finding student based on ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Object> getStudentById(@PathVariable Long id) {
        try {
            Student student = studentService.getStudentById(id);
            return ResponseEntity.ok(student);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    /**
     * API 3: POST http://localhost:8080/students
     * Creates a new student
     *
     * @RequestBody converts the JSON sent by client into a Student object
     *
     * The JSON is converted into a student object defined in Model then stored in repository.
     */
    @PostMapping
    public ResponseEntity<Object> createStudent(@RequestBody Student student) {
        try {
            Student created = studentService.createStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    /**
     * API 4: DELETE http://localhost:8080/students/1
     * Deletes a student by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteStudent(@PathVariable Long id) {
        try {
            String message = studentService.deleteStudent(id);
            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", message);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
}
