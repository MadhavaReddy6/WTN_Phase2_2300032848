package com.wipro.studentrest.repository;

import com.wipro.studentrest.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByDepartment_Name(String departmentName);

    List<Student> findByStudentName(String studentName);

    List<Student> findByMarksGreaterThan(int marks);

    List<Student> findByEmail(String email);

    @Query("SELECT s FROM Student s WHERE s.department.name = :deptName")
    List<Student> findStudentsByDepartmentJPQL(@Param("deptName") String deptName);

    @Query("SELECT s FROM Student s WHERE s.marks >= :minMarks")
    List<Student> findStudentsByMarksJPQL(@Param("minMarks") int minMarks);
}