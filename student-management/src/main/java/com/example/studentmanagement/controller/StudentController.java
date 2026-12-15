package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) { this.studentService = studentService; }

    @GetMapping
    public List<Student> getAll(@RequestParam(required = false) String keyword) {
        return keyword == null || keyword.isBlank() ? studentService.findAll() : studentService.search(keyword);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable long id) {
        Student student = studentService.findById(id);
        return student == null ? notFound(id) : ResponseEntity.ok(student);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Student student) {
        String error = validate(student);
        if (error != null) return ResponseEntity.badRequest().body(Map.of("error", error));
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(student));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable long id, @RequestBody Student student) {
        String error = validate(student);
        if (error != null) return ResponseEntity.badRequest().body(Map.of("error", error));
        Student updated = studentService.update(id, student);
        return updated == null ? notFound(id) : ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable long id) {
        return studentService.delete(id) ? ResponseEntity.noContent().build() : notFound(id);
    }

    private String validate(Student student) {
        if (student.getStudentCode() == null || student.getStudentCode().isBlank()) return "Mã sinh viên không được để trống";
        if (student.getFullName() == null || student.getFullName().isBlank()) return "Họ tên không được để trống";
        if (student.getEmail() == null || !student.getEmail().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) return "Email không hợp lệ";
        if (student.getMajor() == null || student.getMajor().isBlank()) return "Ngành học không được để trống";
        if (student.getGpa() == null || student.getGpa() < 0 || student.getGpa() > 4) return "GPA phải nằm trong khoảng 0 đến 4";
        return null;
    }

    private ResponseEntity<Map<String, String>> notFound(long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Không tìm thấy sinh viên id=" + id));
    }
}
