package com.Student.CourseEnrollmentSystem.repository;
import com.Student.CourseEnrollmentSystem.domain.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseRepository {

    private static final List<Course> courses = new ArrayList<>();

    static {
        courses.add(new Course(
                1l,
                "CSE401",
                "ADVANCE JAVA",
                3.0,
                "MD KAWSER",
                40
        ));
        courses.add(new Course(
                2l,
                "CSE201",
                "JAVA",
                3.0,
                "MD NAYEM AHMED",
                40
        ));
        courses.add(new Course(
                3l,
                "CSE404",
                "ADVANCE WBT",
                3.0,
                "MD XYZ",
                40
        ));
        courses.add(new Course(
                4l,
                "CSE105",
                "CAD",
                1.0,
                "DR MR. XYZ",
                40
        ));
    }
    public List<Course> findAll() {
        return courses;
    }

    public Course findById(Long id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    public void save(Course course) {
        courses.add(course);
    }

    public boolean deleteById(Long id) {
        return courses.removeIf(course -> course.getId().equals(id));
    }
}