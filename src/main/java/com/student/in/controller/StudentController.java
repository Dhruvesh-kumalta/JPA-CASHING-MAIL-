package com.student.in.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.in.entity.Admin;
import com.student.in.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
    private StudentService service;
	 // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<Admin> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStudentById(id));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<Admin>> getAllStudents() {
        return ResponseEntity.ok(service.getAllStudents());
    }
}
