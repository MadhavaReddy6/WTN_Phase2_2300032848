package com.wipro.studentrest.service;

import com.wipro.studentrest.exception.DuplicateStudentException;
import com.wipro.studentrest.exception.InvalidMarksException;
import com.wipro.studentrest.exception.StudentNotFoundException;
import com.wipro.studentrest.model.Student;
import com.wipro.studentrest.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }

    public Student createStudent(Student student) {
        if (student.getEmail() != null && !student.getEmail().isEmpty()) {
            List<Student> existing = repository.findByEmail(student.getEmail());
            if (!existing.isEmpty()) {
                throw new DuplicateStudentException("Student with email " + student.getEmail() + " already exists");
            }
        }
        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }
        return repository.save(student);
    }

    public Student updateStudent(Long id, Student updated) {
        Student existing = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
        existing.setStudentName(updated.getStudentName());
        existing.setEmail(updated.getEmail());
        existing.setMarks(updated.getMarks());
        existing.setDepartment(updated.getDepartment());
        return repository.save(existing);
    }

    public String deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
        repository.deleteById(id);
        return "Student deleted with id " + id;
    }

    public Page<Student> getStudentsPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable);
    }

    public List<Student> sortByName() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "studentName"));
    }

    public List<Student> sortByMarks() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "marks"));
    }

    public List<Student> getByDepartmentJPQL(String deptName) {
        return repository.findStudentsByDepartmentJPQL(deptName);
    }

    public List<Student> getByMarksJPQL(int minMarks) {
        return repository.findStudentsByMarksJPQL(minMarks);
    }

    public List<Student> getByDepartment(String department) {
        return repository.findByDepartment_Name(department);
    }

    public List<Student> getByName(String name) {
        return repository.findByStudentName(name);
    }

    public List<Student> getByMarksGreaterThan(int marks) {
        return repository.findByMarksGreaterThan(marks);
    }
}