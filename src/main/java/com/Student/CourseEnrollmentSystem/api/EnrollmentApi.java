package com.Student.CourseEnrollmentSystem.api;

import com.Student.CourseEnrollmentSystem.domain.Enrollment;
import com.Student.CourseEnrollmentSystem.service.EnrollmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentApi {

    private final EnrollmentService enrollmentService =
            new EnrollmentService();

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(@PathVariable Long id) {
        return enrollmentService.getEnrollmentById(id);
    }

    @PostMapping
    public String enrollStudent(@RequestBody Enrollment enrollment) {

        enrollmentService.enrollStudent(enrollment);

        return "Enrollment completed successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable Long id) {

        boolean deleted =
                enrollmentService.deleteEnrollment(id);

        if (deleted) {
            return "Enrollment deleted successfully";
        }

        return "Enrollment not found";
    }
}