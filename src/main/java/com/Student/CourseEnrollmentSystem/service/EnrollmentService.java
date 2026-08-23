package com.Student.CourseEnrollmentSystem.service;

import com.Student.CourseEnrollmentSystem.domain.Course;
import com.Student.CourseEnrollmentSystem.domain.Enrollment;
import com.Student.CourseEnrollmentSystem.domain.Student;
import com.Student.CourseEnrollmentSystem.repository.CourseRepository;
import com.Student.CourseEnrollmentSystem.repository.EnrollmentRepository;
import com.Student.CourseEnrollmentSystem.repository.StudentRepository;

import java.util.List;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository =
            new EnrollmentRepository();

    private final StudentRepository studentRepository =
            new StudentRepository();

    private final CourseRepository courseRepository =
            new CourseRepository();

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id);
    }

    public void enrollStudent(Enrollment enrollment) {

        Student student =
                studentRepository.findById(enrollment.getStudentId());

        if (student == null) {
            throw new RuntimeException("Student not found.");
        }

        Course course =
                courseRepository.findById(enrollment.getCourseId());

        if (course == null) {
            throw new RuntimeException("Course not found.");
        }

        int currentEnrollmentCount = 0;

        for (Enrollment e : enrollmentRepository.findAll()) {
            if (e.getCourseId().equals(enrollment.getCourseId())) {
                currentEnrollmentCount++;
            }

            if (e.getStudentId().equals(enrollment.getStudentId())
                    && e.getCourseId().equals(enrollment.getCourseId())) {

                throw new RuntimeException(
                        "Student already enrolled in this course."
                );
            }
        }

        if (currentEnrollmentCount >= course.getCapacity()) {
            throw new RuntimeException("Course capacity exceeded.");
        }

        Double grade = enrollment.getGrade();

        if (grade != null && (grade < 0.0 || grade > 4.0)) {
            throw new RuntimeException(
                    "Grade must be between 0.00 and 4.00."
            );
        }

        enrollmentRepository.save(enrollment);
    }

    public boolean deleteEnrollment(Long id) {
        return enrollmentRepository.deleteById(id);
    }
}