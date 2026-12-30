package com.wipro.studentrest.controller;

import com.wipro.studentrest.model.Marks;
import com.wipro.studentrest.repository.MarksRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marks")
@Tag(name = "Marks API", description = "Marks Module endpoints")
public class MarksController {

    private final MarksRepository repository;

    public MarksController(MarksRepository repository) {
        this.repository = repository;
    }

    @Operation(summary = "Get all marks")
    @GetMapping
    public List<Marks> getAll() {
        return repository.findAll();
    }

    @Operation(summary = "Get marks by student ID")
    @GetMapping("/student/{studentId}")
    public List<Marks> getByStudent(@PathVariable Long studentId) {
        return repository.findByStudentId(studentId);
    }

    @Operation(summary = "Add a marks record")
    @PostMapping
    public Marks create(@RequestBody Marks marks) {
        return repository.save(marks);
    }

    @Operation(summary = "Delete marks record")
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "Marks deleted with id " + id;
    }
}