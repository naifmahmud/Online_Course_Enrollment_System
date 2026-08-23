package com.Student.CourseEnrollmentSystem.repository;
import com.Student.CourseEnrollmentSystem.domain.Enrollment;

import java.util.*;

public class EnrollmentRepository {

    private static final List<Enrollment> enrollments = new ArrayList<>();

    static {
        enrollments.add(new Enrollment(
                1l,
                1l,
                1l,
                "Summer 2026",
                3.00
        ));
        enrollments.add(new Enrollment(
                2l,
                2l,
                2l,
                "Summer 2026",
                3.50
        ));
        enrollments.add(new Enrollment(
                3l,
                3l,
                3l,
                "Spring 2026",
                3.00
        ));
        enrollments.add(new Enrollment(
                4l,
                5l,
                6l,
                "Summer 2026",
                3.30
        ));
        enrollments.add(new Enrollment(
                5l,
                6l,
                8l,
                "Summer 2026",
                3.10
        ));
        enrollments.add(new Enrollment(
                6l,
                7l,
                98l,
                "Summer 2026",
                3.06
        ));
        enrollments.add(new Enrollment(
                7l,
                8l,
                9l,
                "Summer 2026",
                3.80
        ));
        enrollments.add(new Enrollment(
                10l,
                56l,
                87l,
                "Summer 2026",
                3.00
        ));
    }
    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Enrollment findById(Long id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId().equals(id)) {
                return enrollment;
            }
        }
        return null;
    }

    public void save(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public boolean deleteById(Long id) {
        return enrollments.removeIf(enrollment -> enrollment.getId().equals(id));
    }
}
