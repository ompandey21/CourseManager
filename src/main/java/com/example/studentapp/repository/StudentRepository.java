package com.example.studentapp.repository;

import com.example.studentapp.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {
    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Student> studentRowMapper = (rs, rowNum) -> new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("course")
    );

    public int save(Student student) { // [cite: 16]
        return jdbcTemplate.update("INSERT INTO students (id, name, email, course) VALUES (?, ?, ?, ?)",
                student.getId(), student.getName(), student.getEmail(), student.getCourse());
    }

    public List<Student> findAll() { // [cite: 18]
        return jdbcTemplate.query("SELECT * FROM students", studentRowMapper);
    }

    public Student findById(Integer id) { // [cite: 19]
        return jdbcTemplate.queryForObject("SELECT * FROM students WHERE id = ?", studentRowMapper, id);
    }

    public int update(Student student, Integer id) { // [cite: 20]
        return jdbcTemplate.update("UPDATE students SET name = ?, email = ?, course = ? WHERE id = ?",
                student.getName(), student.getEmail(), student.getCourse(), id);
    }

    public int deleteById(Integer id) { // [cite: 21]
        return jdbcTemplate.update("DELETE FROM students WHERE id = ?", id);
    }
}