package com.wipro.studentrest.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wipro.studentrest.exception.StudentNotFoundException;
import com.wipro.studentrest.model.Student;
import com.wipro.studentrest.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Student makeStudent(Long id, String name, String email, int marks) {
        Student s = new Student();
        s.setStudentId(id);
        s.setStudentName(name);
        s.setEmail(email);
        s.setMarks(marks);
        return s;
    }

    @Test
    void testGetAllStudents() throws Exception {
        List<Student> students = List.of(
            makeStudent(1L, "Arjun Sharma", "arjun@college.edu", 85),
            makeStudent(2L, "Priya Patel", "priya@college.edu", 92)
        );
        when(service.getAllStudents()).thenReturn(students);
        mockMvc.perform(get("/students"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void testGetStudentById() throws Exception {
        Student s = makeStudent(1L, "Arjun Sharma", "arjun@college.edu", 85);
        when(service.getStudentById(1L)).thenReturn(s);
        mockMvc.perform(get("/students/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.studentName").value("Arjun Sharma"))
            .andExpect(jsonPath("$.marks").value(85));
    }

    @Test
    void testGetStudentById_NotFound() throws Exception {
        when(service.getStudentById(99L)).thenThrow(new StudentNotFoundException("Student not found with id: 99"));
        mockMvc.perform(get("/students/99"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value("Student not found with id: 99"));
    }

    @Test
    void testCreateStudent() throws Exception {
        Student input = makeStudent(null, "Sneha Iyer", "sneha@college.edu", 88);
        Student saved = makeStudent(4L, "Sneha Iyer", "sneha@college.edu", 88);
        when(service.createStudent(any(Student.class))).thenReturn(saved);
        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.studentId").value(4))
            .andExpect(jsonPath("$.studentName").value("Sneha Iyer"));
    }

    @Test
    void testCreateStudent_ValidationError() throws Exception {
        Student invalid = makeStudent(null, "", "bad-email", 150);
        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalid)))
            .andExpect(status().isBadRequest());
    }
}
