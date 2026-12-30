package com.wipro.studentrest.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(StudentNotFoundException ex) {
        Map<String, String> e = new HashMap<>(); e.put("error", ex.getMessage());
        return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(DuplicateStudentException.class)
    public ResponseEntity<Map<String, String>> handleDuplicate(DuplicateStudentException ex) {
        Map<String, String> e = new HashMap<>(); e.put("error", ex.getMessage());
        return new ResponseEntity<>(e, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(InvalidMarksException.class)
    public ResponseEntity<Map<String, String>> handleInvalidMarks(InvalidMarksException ex) {
        Map<String, String> e = new HashMap<>(); e.put("error", ex.getMessage());
        return new ResponseEntity<>(e, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(fe -> errors.put(fe.getField(), fe.getDefaultMessage()));
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}