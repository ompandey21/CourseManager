package com.example.studentapp.service;

import com.example.studentapp.model.Student;
import com.example.studentapp.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(Student student) { repository.save(student); }
    public List<Student> getAllStudents() { return repository.findAll(); }
    public Student getStudentById(Integer id) { return repository.findById(id); }
    public void updateStudent(Student student, Integer id) { repository.update(student, id); }
    public void deleteStudent(Integer id) { repository.deleteById(id); }
}