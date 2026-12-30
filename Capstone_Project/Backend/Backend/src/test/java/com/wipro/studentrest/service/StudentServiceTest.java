package com.wipro.studentrest.service;

import com.wipro.studentrest.exception.DuplicateStudentException;
import com.wipro.studentrest.exception.InvalidMarksException;
import com.wipro.studentrest.exception.StudentNotFoundException;
import com.wipro.studentrest.model.Student;
import com.wipro.studentrest.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    private Student sampleStudent;

    @BeforeEach
    void setUp() {
        sampleStudent = new Student();
        sampleStudent.setStudentId(1L);
        sampleStudent.setStudentName("Arjun Sharma");
        sampleStudent.setEmail("arjun@college.edu");
        sampleStudent.setMarks(85);
    }

    @Test
    void testCreateStudent() {
        when(repository.findByEmail(sampleStudent.getEmail())).thenReturn(List.of());
        when(repository.save(sampleStudent)).thenReturn(sampleStudent);
        Student saved = service.createStudent(sampleStudent);
        assertNotNull(saved);
        assertEquals("Arjun Sharma", saved.getStudentName());
        verify(repository, times(1)).save(sampleStudent);
    }

    @Test
    void testGetAllStudents() {
        when(repository.findAll()).thenReturn(List.of(sampleStudent));
        List<Student> students = service.getAllStudents();
        assertEquals(1, students.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testGetStudentById() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleStudent));
        Student found = service.getStudentById(1L);
        assertEquals("Arjun Sharma", found.getStudentName());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testGetStudentById_NotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(StudentNotFoundException.class, () -> service.getStudentById(99L));
        verify(repository, times(1)).findById(99L);
    }

    @Test
    void testDeleteStudent() {
        when(repository.existsById(1L)).thenReturn(true);
        doNothing().when(repository).deleteById(1L);
        String result = service.deleteStudent(1L);
        assertTrue(result.contains("deleted"));
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteStudent_NotFound() {
        when(repository.existsById(99L)).thenReturn(false);
        assertThrows(StudentNotFoundException.class, () -> service.deleteStudent(99L));
    }

    @Test
    void testDuplicateEmail() {
        when(repository.findByEmail(sampleStudent.getEmail())).thenReturn(List.of(sampleStudent));
        assertThrows(DuplicateStudentException.class, () -> service.createStudent(sampleStudent));
    }

    @Test
    void testInvalidMarks() {
        Student badStudent = new Student();
        badStudent.setStudentName("Test");
        badStudent.setEmail("test@college.edu");
        badStudent.setMarks(150);
        assertThrows(InvalidMarksException.class, () -> service.createStudent(badStudent));
    }
}
