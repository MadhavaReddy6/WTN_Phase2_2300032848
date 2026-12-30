package com.wipro.studentrest.controller;

import com.wipro.studentrest.model.Department;
import com.wipro.studentrest.repository.DepartmentRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
@Tag(name = "Department API", description = "Department Module endpoints")
public class DepartmentController {

    private final DepartmentRepository repository;

    public DepartmentController(DepartmentRepository repository) {
        this.repository = repository;
    }

    @Operation(summary = "Get all departments")
    @GetMapping
    public List<Department> getAll() {
        return repository.findAll();
    }

    @Operation(summary = "Get department by ID")
    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @Operation(summary = "Create a new department")
    @PostMapping
    public Department create(@RequestBody Department department) {
        return repository.save(department);
    }

    @Operation(summary = "Update department")
    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department updated) {
        Department d = repository.findById(id).orElse(null);
        if (d == null) return null;
        d.setName(updated.getName());
        return repository.save(d);
    }

    @Operation(summary = "Delete department")
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "Department deleted with id " + id;
    }
}