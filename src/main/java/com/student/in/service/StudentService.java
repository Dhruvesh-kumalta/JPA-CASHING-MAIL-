package com.student.in.service;

import java.util.List;
import com.student.in.entity.Student;

public interface StudentService {

    Student saveStudent(Student student);

    Student getStudentById(Long id);

    List<Student> getAllStudents();

    Student updateStudent(Long id, Student student);

    String deleteStudent(Long id);
}
