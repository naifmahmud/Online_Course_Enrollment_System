package com.Student.CourseEnrollmentSystem.api;

import com.Student.CourseEnrollmentSystem.domain.Student;
import com.Student.CourseEnrollmentSystem.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentApi {

    private final StudentService studentService = new StudentService();

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        studentService.addStudent(student);
        return "Student added successfully";
    }
    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        boolean updated = studentService.updateStudent(id, student);

        if (updated) {
            return "Student updated successfully";
        }

        return "Student not found";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        boolean deleted = studentService.deleteStudent(id);

        if (deleted) {
            return "Student deleted successfully";
        }

        return "Student not found";
    }
}