package com.wipro.studentrest.controller;
import com.wipro.studentrest.model.Student;
import com.wipro.studentrest.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository repository;
    public StudentController(StudentRepository repository) { this.repository = repository; }
    @GetMapping
    public List<Student> getAllStudents() { return repository.findAll(); }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) { return repository.findById(id).orElse(null); }
    @PostMapping
    public Student createStudent(@RequestBody Student student) { return repository.save(student); }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student updated) {
        Student existing = repository.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setStudentName(updated.getStudentName());
        existing.setDepartment(updated.getDepartment());
        existing.setEmail(updated.getEmail());
        existing.setMarks(updated.getMarks());
        return repository.save(existing);
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        repository.deleteById(id);
        return "Student deleted with id " + id;
    }
    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(@PathVariable String department) { return repository.findByDepartment(department); }
    @GetMapping("/name/{name}")
    public List<Student> getByName(@PathVariable String name) { return repository.findByStudentName(name); }
    @GetMapping("/marks/{marks}")
    public List<Student> getByMarksGreaterThan(@PathVariable int marks) { return repository.findByMarksGreaterThan(marks); }
}