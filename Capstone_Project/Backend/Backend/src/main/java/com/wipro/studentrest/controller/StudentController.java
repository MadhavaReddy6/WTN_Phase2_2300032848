package com.wipro.studentrest.controller;

import com.wipro.studentrest.model.Student;
import com.wipro.studentrest.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@Tag(name = "Student API", description = "CRUD and advanced query endpoints for Student Management")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @Operation(summary = "Get all students", description = "Returns a list of all students in the database")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved all students")
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @Operation(summary = "Get student by ID", description = "Returns a single student for the given ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Student found"),
            @ApiResponse(responseCode = "404", description = "Student not found")
    })
    @GetMapping("/{id}")
    public Student getStudentById(
            @Parameter(description = "ID of the student to retrieve", example = "1") @PathVariable Long id) {
        return service.getStudentById(id);
    }

    @Operation(summary = "Create new student", description = "Creates a new student in the database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Student created"),
            @ApiResponse(responseCode = "400", description = "Validation error"),
            @ApiResponse(responseCode = "409", description = "Duplicate email")
    })
    @PostMapping
    public Student createStudent(@Valid @RequestBody Student student) {
        return service.createStudent(student);
    }

    @Operation(summary = "Update student", description = "Updates an existing student for the given ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Student updated"),
            @ApiResponse(responseCode = "404", description = "Student not found")
    })
    @PutMapping("/{id}")
    public Student updateStudent(
            @Parameter(description = "ID of the student to update") @PathVariable Long id,
            @Valid @RequestBody Student updated) {
        return service.updateStudent(id, updated);
    }

    @Operation(summary = "Delete student", description = "Deletes a student for the given ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Student deleted"),
            @ApiResponse(responseCode = "404", description = "Student not found")
    })
    @DeleteMapping("/{id}")
    public String deleteStudent(
            @Parameter(description = "ID of the student to delete") @PathVariable Long id) {
        return service.deleteStudent(id);
    }

    @Operation(summary = "Get students page by page", description = "Returns a page of students")
    @GetMapping("/page")
    public Page<Student> getStudentsPage(
            @Parameter(description = "Page index (0-based)", example = "0") @RequestParam int page,
            @Parameter(description = "Number of students per page", example = "2") @RequestParam int size) {
        return service.getStudentsPage(page, size);
    }

    @Operation(summary = "Sort students by name", description = "Returns all students sorted ascending by name")
    @GetMapping("/sort/name")
    public List<Student> sortByName() {
        return service.sortByName();
    }

    @Operation(summary = "Sort students by marks", description = "Returns all students sorted descending by marks")
    @GetMapping("/sort/marks")
    public List<Student> sortByMarks() {
        return service.sortByMarks();
    }

    @Operation(summary = "Custom JPQL - department", description = "Returns students in a given department using JPQL")
    @GetMapping("/jpql/dept/{deptName}")
    public List<Student> getByDepartmentJPQL(
            @Parameter(description = "Department name", example = "CSE") @PathVariable String deptName) {
        return service.getByDepartmentJPQL(deptName);
    }

    @Operation(summary = "Custom JPQL - minimum marks", description = "Returns students with marks >= minMarks using JPQL")
    @GetMapping("/jpql/marks/{minMarks}")
    public List<Student> getByMarksJPQL(
            @Parameter(description = "Minimum marks value", example = "80") @PathVariable int minMarks) {
        return service.getByMarksJPQL(minMarks);
    }

    @Operation(summary = "Find by department", description = "Derived query - students by department name")
    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(@PathVariable String department) {
        return service.getByDepartment(department);
    }

    @Operation(summary = "Find by name", description = "Derived query - students by name")
    @GetMapping("/name/{name}")
    public List<Student> getByName(@PathVariable String name) {
        return service.getByName(name);
    }

    @Operation(summary = "Find by marks greater than", description = "Derived query - students with marks > given value")
    @GetMapping("/marks/{marks}")
    public List<Student> getByMarksGreaterThan(@PathVariable int marks) {
        return service.getByMarksGreaterThan(marks);
    }
}