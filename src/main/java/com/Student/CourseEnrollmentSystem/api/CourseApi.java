package com.Student.CourseEnrollmentSystem.api;

import com.Student.CourseEnrollmentSystem.domain.Course;
import com.Student.CourseEnrollmentSystem.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseApi {

    private final CourseService courseService = new CourseService();

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }

    @PostMapping
    public String addCourse(@RequestBody Course course) {
        courseService.addCourse(course);
        return "Course added successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {

        boolean deleted = courseService.deleteCourse(id);

        if (deleted) {
            return "Course deleted successfully";
        }

        return "Course not found";
    }
}