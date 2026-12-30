package com.wipro.studentrest.controller;
import com.wipro.studentrest.model.Student;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {
    private final List<Student> students = new ArrayList<>();
    private Long nextId = 1L;
    public StudentController() {
        students.add(new Student(nextId++, "Arjun Sharma", "CSE", "arjun@college.edu", 85));
        students.add(new Student(nextId++, "Priya Patel", "ECE", "priya@college.edu", 92));
        students.add(new Student(nextId++, "Rahul Verma", "CSE", "rahul@college.edu", 78));
    }
    @GetMapping
    public List<Student> getAllStudents() { return students; }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return students.stream().filter(s -> s.getStudentId().equals(id)).findFirst().orElse(null);
    }
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        student.setStudentId(nextId++); students.add(student); return student;
    }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student updated) {
        for (Student s : students) {
            if (s.getStudentId().equals(id)) {
                s.setStudentName(updated.getStudentName());
                s.setDepartment(updated.getDepartment());
                s.setEmail(updated.getEmail());
                s.setMarks(updated.getMarks());
                return s;
            }
        }
        return null;
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        boolean removed = students.removeIf(s -> s.getStudentId().equals(id));
        return removed ? "Student deleted with id " + id : "Student not found with id " + id;
    }
}