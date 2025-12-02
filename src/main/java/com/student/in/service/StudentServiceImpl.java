package com.student.in.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.student.in.entity.Student;
import com.student.in.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repo;

    @Override
    @CachePut(value = "students", key = "#result.id")
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    @Override
    @Cacheable(value = "students", key = "#id")
    public Student getStudentById(Long id) {
    	System.err.println("GET DATA FROM DATABASE");
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    @Override
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    @Override
    @CachePut(value = "students", key = "#id")
    public Student updateStudent(Long id, Student student) {
        Student old = getStudentById(id);

        old.setName(student.getName());
        old.setRoll(student.getRoll());
        old.setClassName(student.getClassName());
        old.setFatherName(student.getFatherName());
        old.setPhone(student.getPhone());

        return repo.save(old);
    }

    @Override
    @CacheEvict(value = "students", key = "#id")
    public String deleteStudent(Long id) {
        repo.deleteById(id);
        return "Student deleted with id " + id;
    }
}
