package com.example.studentapp.model;

public class Student {
    private Integer id; // [cite: 6]
    private String name; // [cite: 7]
    private String email; // [cite: 8]
    private String course; // [cite: 9]

    // Constructors, Getters, and Setters
    public Student() {}

    public Student(Integer id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}
