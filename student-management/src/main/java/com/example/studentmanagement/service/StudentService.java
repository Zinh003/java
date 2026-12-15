package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public StudentService() {
        create(new Student(null, "SV001", "Nguyễn Văn An", "an@example.com", "Công nghệ thông tin", 3.4));
        create(new Student(null, "SV002", "Trần Thị Bình", "binh@example.com", "Kế toán", 3.7));
    }

    public List<Student> findAll() {
        return students.values().stream().sorted(Comparator.comparing(Student::getId)).toList();
    }

    public Student findById(long id) { return students.get(id); }

    public List<Student> search(String keyword) {
        String query = keyword.toLowerCase().trim();
        return findAll().stream().filter(student ->
                student.getFullName().toLowerCase().contains(query)
                        || student.getStudentCode().toLowerCase().contains(query)
                        || student.getMajor().toLowerCase().contains(query)
                        || student.getEmail().toLowerCase().contains(query)).toList();
    }

    public Student create(Student student) {
        student.setId(sequence.incrementAndGet());
        students.put(student.getId(), student);
        return student;
    }

    public Student update(long id, Student input) {
        input.setId(id);
        return students.computeIfPresent(id, (key, oldValue) -> input);
    }

    public boolean delete(long id) { return students.remove(id) != null; }
}
