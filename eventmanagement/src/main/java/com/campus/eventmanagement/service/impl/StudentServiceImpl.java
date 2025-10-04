package com.campus.eventmanagement.service.impl;

import com.campus.eventmanagement.model.Student;
import com.campus.eventmanagement.repository.StudentRepository;
import com.campus.eventmanagement.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepo;

    public StudentServiceImpl(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    @Override
    public Student addStudent(Student student) {
        if(student.getName() == null || student.getEmail() == null) {
            throw new RuntimeException("Name and Email cannot be empty!");
        }
        return studentRepo.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found!"));
    }
}
