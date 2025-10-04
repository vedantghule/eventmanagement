package com.campus.eventmanagement.service;

import com.campus.eventmanagement.model.Student;
import java.util.List;

public interface StudentService {
    Student addStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
}
