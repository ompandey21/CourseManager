package com.example.studentapp.controller;

import com.example.studentapp.model.Student;
import com.example.studentapp.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping // [cite: 24]
    public String createStudent(@RequestBody Student student) {
        service.addStudent(student);
        return "Student created successfully!";
    }

    @GetMapping // [cite: 26]
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}") // [cite: 27]
    public Student getStudent(@PathVariable Integer id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}") // [cite: 28]
    public String updateStudent(@PathVariable Integer id, @RequestBody Student student) {
        service.updateStudent(student, id);
        return "Student updated successfully!";
    }

    @DeleteMapping("/{id}") // [cite: 29]
    public String deleteStudent(@PathVariable Integer id) {
        service.deleteStudent(id);
        return "Student deleted successfully!";
    }
}