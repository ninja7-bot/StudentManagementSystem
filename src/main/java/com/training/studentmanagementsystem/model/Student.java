package com.training.studentmanagementsystem.model;

/**
 * Student Model Class
 * This represents what a Student looks like in our system
 * Basically, files or models are templates for the data to be stored.
 * In here, the Student Model has attributes id, name, email and such.
 * So, the Student Model class will define a template based on which the data for the
 * students will be stored in our repository.
 */
public class Student {

    private Long id;
    private String name;
    private String email;
    private String course;
    private Integer age;
    private String grade;

    // Empty constructor
    public Student() {
    }

    // Constructor with all fields
    public Student(Long id, String name, String email, String course, Integer age, String grade) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.age = age;
        this.grade = grade;
    }

    // Reading values / Get values.
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public Integer getAge() {
        return age;
    }

    public String getGrade() {
        return grade;
    }

    // Writing values / Set values.
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}