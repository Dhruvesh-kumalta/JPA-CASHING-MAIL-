package com.student.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.in.entity.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
