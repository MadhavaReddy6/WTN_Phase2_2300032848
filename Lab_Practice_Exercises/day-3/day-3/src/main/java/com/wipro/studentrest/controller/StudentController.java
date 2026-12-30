package com.wipro.studentrest.controller;
import com.wipro.studentrest.model.Student;
import com.wipro.studentrest.repository.StudentRepository;
import org.springframework.data.domain.*;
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
        existing.setEmail(updated.getEmail());
        existing.setMarks(updated.getMarks());
        existing.setDepartment(updated.getDepartment());
        return repository.save(existing);
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        repository.deleteById(id);
        return "Student deleted with id " + id;
    }
    @GetMapping("/page")
    public Page<Student> getStudentsPage(@RequestParam int page, @RequestParam int size) {
        return repository.findAll(PageRequest.of(page, size));
    }
    @GetMapping("/sort/name")
    public List<Student> sortByName() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "studentName"));
    }
    @GetMapping("/sort/marks")
    public List<Student> sortByMarks() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "marks"));
    }
    @GetMapping("/jpql/dept/{deptName}")
    public List<Student> getByDepartmentJPQL(@PathVariable String deptName) {
        return repository.findStudentsByDepartmentJPQL(deptName);
    }
    @GetMapping("/jpql/marks/{minMarks}")
    public List<Student> getByMarksJPQL(@PathVariable int minMarks) {
        return repository.findStudentsByMarksJPQL(minMarks);
    }
    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(@PathVariable String department) {
        return repository.findByDepartment_Name(department);
    }
    @GetMapping("/name/{name}")
    public List<Student> getByName(@PathVariable String name) {
        return repository.findByStudentName(name);
    }
    @GetMapping("/marks/{marks}")
    public List<Student> getByMarksGreaterThan(@PathVariable int marks) {
        return repository.findByMarksGreaterThan(marks);
    }
}