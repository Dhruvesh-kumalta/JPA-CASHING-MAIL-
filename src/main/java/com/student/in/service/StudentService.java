package com.student.in.service;

import java.util.List;
import com.student.in.entity.Admin;

public interface StudentService {

    Admin saveStudent(Admin student);

    Admin getStudentById(Long id);

    List<Admin> getAllStudents();

    Admin updateStudent(Long id, Admin student);

    String deleteStudent(Long id);
    
  
}
