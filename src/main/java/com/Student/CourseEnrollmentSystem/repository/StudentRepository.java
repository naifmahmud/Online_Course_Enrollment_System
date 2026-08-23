package com.Student.CourseEnrollmentSystem.repository;

import com.Student.CourseEnrollmentSystem.domain.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    private static final List<Student> students = new ArrayList<>();

    static {
        students.add(new Student(
                1l,
                "Naif Mahmud",
                "naif@gmail.com",
                "CSE",
                2023
        ));
        students.add(new Student(
                2l,
                "Mahmud",
                "mahmud@gmail.com",
                "BBA",
                2024
        ));
        students.add(new Student(
                3l,
                "Naif",
                "naif123@gmail.com",
                "CSE",
                2023
        ));
        students.add(new Student(
                4l,
                "Polas",
                "polas@gmail.com",
                "CSE",
                2022
        ));
        students.add(new Student(
                5l,
                "Alu",
                "alu@gmail.com",
                "CSE",
                2023
        ));
    }
    public List<Student> findAll() {
        return students;
    }

    public Student findById(Long id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }

    public void save(Student student) {
        students.add(student);
    }

    public boolean update(Long id, Student updatedStudent) {
        for(int i=0; i<students.size(); i++) {
            if(students.get(i).getId().equals(id)) {
                updatedStudent.setId(id);
                return true;
            }
        }
        return false;
    }

    public boolean deleteById(Long id) {
        return students.removeIf(student -> student.getId().equals(id));
    }
}