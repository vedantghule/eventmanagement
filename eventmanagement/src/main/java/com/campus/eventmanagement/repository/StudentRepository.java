package com.campus.eventmanagement.repository;

import com.campus.eventmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long>
{

}
