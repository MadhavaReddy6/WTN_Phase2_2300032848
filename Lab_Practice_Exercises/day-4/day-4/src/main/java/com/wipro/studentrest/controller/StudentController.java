package com.wipro.studentrest.controller;
import com.wipro.studentrest.model.Student;
import com.wipro.studentrest.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }
    @GetMapping
    public List<Student> getAllStudents() { return service.getAllStudents(); }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) { return service.getStudentById(id); }
    @PostMapping
    public Student createStudent(@Valid @RequestBody Student student) { return service.createStudent(student); }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @Valid @RequestBody Student updated) { return service.updateStudent(id, updated); }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) { return service.deleteStudent(id); }
    @GetMapping("/page")
    public Page<Student> getStudentsPage(@RequestParam int page, @RequestParam int size) { return service.getStudentsPage(page, size); }
    @GetMapping("/sort/name")
    public List<Student> sortByName() { return service.sortByName(); }
    @GetMapping("/sort/marks")
    public List<Student> sortByMarks() { return service.sortByMarks(); }
    @GetMapping("/jpql/dept/{deptName}")
    public List<Student> getByDepartmentJPQL(@PathVariable String deptName) { return service.getByDepartmentJPQL(deptName); }
    @GetMapping("/jpql/marks/{minMarks}")
    public List<Student> getByMarksJPQL(@PathVariable int minMarks) { return service.getByMarksJPQL(minMarks); }
    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(@PathVariable String department) { return service.getByDepartment(department); }
    @GetMapping("/name/{name}")
    public List<Student> getByName(@PathVariable String name) { return service.getByName(name); }
    @GetMapping("/marks/{marks}")
    public List<Student> getByMarksGreaterThan(@PathVariable int marks) { return service.getByMarksGreaterThan(marks); }
}