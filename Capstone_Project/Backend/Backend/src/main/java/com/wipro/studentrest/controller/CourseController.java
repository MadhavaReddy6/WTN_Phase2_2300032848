package com.wipro.studentrest.controller;

import com.wipro.studentrest.model.Course;
import com.wipro.studentrest.repository.CourseRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@Tag(name = "Course API", description = "Course Module endpoints")
public class CourseController {

    private final CourseRepository repository;

    public CourseController(CourseRepository repository) {
        this.repository = repository;
    }

    @Operation(summary = "Get all courses")
    @GetMapping
    public List<Course> getAll() {
        return repository.findAll();
    }

    @Operation(summary = "Get course by ID")
    @GetMapping("/{id}")
    public Course getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @Operation(summary = "Create a new course")
    @PostMapping
    public Course create(@RequestBody Course course) {
        return repository.save(course);
    }

    @Operation(summary = "Update course")
    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @RequestBody Course updated) {
        Course c = repository.findById(id).orElse(null);
        if (c == null) return null;
        c.setCourseName(updated.getCourseName());
        return repository.save(c);
    }

    @Operation(summary = "Delete course")
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "Course deleted with id " + id;
    }
}