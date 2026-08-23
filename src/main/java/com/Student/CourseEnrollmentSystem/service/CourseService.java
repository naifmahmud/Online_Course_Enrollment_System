package com.Student.CourseEnrollmentSystem.service;

import com.Student.CourseEnrollmentSystem.domain.Course;
import com.Student.CourseEnrollmentSystem.repository.CourseRepository;

import java.util.List;

public class CourseService {

    private final CourseRepository courseRepository = new CourseRepository();

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public void addCourse(Course course) {

        if (courseRepository.findById(course.getId()) != null) {
            throw new RuntimeException("Course ID already exists.");
        }

        courseRepository.save(course);
    }

    public boolean deleteCourse(Long id) {
        return courseRepository.deleteById(id);
    }
}