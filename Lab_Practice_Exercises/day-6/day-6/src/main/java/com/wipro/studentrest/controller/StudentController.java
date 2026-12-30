package com.wipro.studentrest.controller;
import com.wipro.studentrest.model.Student;
import com.wipro.studentrest.service.StudentService;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/students")
@Tag(name = "Student API", description = "CRUD and advanced query endpoints")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }
    @Operation(summary = "Get all students", description = "Returns all students")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved all students")
    @GetMapping public List<Student> getAllStudents() { return service.getAllStudents(); }
    @Operation(summary = "Get student by ID", description = "Returns a single student")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Student found"), @ApiResponse(responseCode = "404", description = "Student not found")})
    @GetMapping("/{id}") public Student getStudentById(@Parameter(description = "Student ID") @PathVariable Long id) { return service.getStudentById(id); }
    @Operation(summary = "Create new student", description = "Creates a new student")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Student created"), @ApiResponse(responseCode = "400", description = "Validation error")})
    @PostMapping public Student createStudent(@Valid @RequestBody Student student) { return service.createStudent(student); }
    @Operation(summary = "Update student", description = "Updates existing student")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Student updated"), @ApiResponse(responseCode = "404", description = "Student not found")})
    @PutMapping("/{id}") public Student updateStudent(@PathVariable Long id, @Valid @RequestBody Student updated) { return service.updateStudent(id, updated); }
    @Operation(summary = "Delete student", description = "Deletes a student")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Student deleted"), @ApiResponse(responseCode = "404", description = "Student not found")})
    @DeleteMapping("/{id}") public String deleteStudent(@PathVariable Long id) { return service.deleteStudent(id); }
    @Operation(summary = "Paginated students", description = "Returns students page by page")
    @GetMapping("/page") public Page<Student> getStudentsPage(@RequestParam int page, @RequestParam int size) { return service.getStudentsPage(page, size); }
    @Operation(summary = "Sort students by name", description = "Sorts ascending by studentName")
    @GetMapping("/sort/name") public List<Student> sortByName() { return service.sortByName(); }
    @Operation(summary = "Sort students by marks", description = "Sorts descending by marks")
    @GetMapping("/sort/marks") public List<Student> sortByMarks() { return service.sortByMarks(); }
    @Operation(summary = "JPQL by department", description = "Returns students by department name via JPQL")
    @GetMapping("/jpql/dept/{deptName}") public List<Student> getByDepartmentJPQL(@PathVariable String deptName) { return service.getByDepartmentJPQL(deptName); }
    @Operation(summary = "JPQL by min marks", description = "Returns students with marks >= minMarks")
    @GetMapping("/jpql/marks/{minMarks}") public List<Student> getByMarksJPQL(@PathVariable int minMarks) { return service.getByMarksJPQL(minMarks); }
    @GetMapping("/department/{department}") public List<Student> getByDepartment(@PathVariable String department) { return service.getByDepartment(department); }
    @GetMapping("/name/{name}") public List<Student> getByName(@PathVariable String name) { return service.getByName(name); }
    @GetMapping("/marks/{marks}") public List<Student> getByMarksGreaterThan(@PathVariable int marks) { return service.getByMarksGreaterThan(marks); }
}