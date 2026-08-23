package com.Student.CourseEnrollmentSystem.service;

import com.Student.CourseEnrollmentSystem.domain.Student;
import com.Student.CourseEnrollmentSystem.repository.StudentRepository;

import java.util.List;

public class StudentService {

    private final StudentRepository studentRepository = new StudentRepository();

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public void addStudent(Student student) {

        if (studentRepository.findById(student.getId()) != null) {
            throw new RuntimeException("Student ID already exists.");
        }

        studentRepository.save(student);
    }

    public boolean updateStudent(Long id, Student student) {

        Student exitStudent = studentRepository.findById(id);
        if (exitStudent == null) {
            return false;
        }
        return studentRepository.update(id,student);
    }


    public boolean deleteStudent(Long id) {
        return studentRepository.deleteById(id);
    }
}