package com.student.in.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.student.in.entity.Admin;
import com.student.in.service.EmailService;
import com.student.in.service.StudentService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private StudentService service;
    @Autowired
    EmailService emailService;
    // Create
    @PostMapping
    public ResponseEntity<Admin> createStudent(@RequestBody Admin student) {
        return new ResponseEntity<>(service.saveStudent(student), HttpStatus.CREATED);
    }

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

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Admin> updateStudent(
            @PathVariable Long id,
            @RequestBody Admin student) {

        return ResponseEntity.ok(service.updateStudent(id, student));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        return ResponseEntity.ok(service.deleteStudent(id));
    }
    //send mail
    @PostMapping("/send-mail/{id}")
    public ResponseEntity<String> sendMailToStudent(
            @PathVariable Long id,
            @RequestParam String subject,
            @RequestParam String message) {

        Admin student = service.getStudentById(id);

        if (student.getEmail() == null) {
            return ResponseEntity.badRequest().body("Student email not found!");
        }

        emailService.sendEmail(student.getEmail(), subject, message);

        return ResponseEntity.ok("Mail sent to: " + student.getEmail());
    }
    // Send email to all students
    @PostMapping("/send-mail-to-all")
    public ResponseEntity<String> sendMailToAllStudents(
            @RequestParam String subject,
            @RequestParam String message) {

        List<Admin> students = service.getAllStudents();

        for (Admin s : students) {
            if (s.getEmail() != null) {
                emailService.sendEmail(s.getEmail(), subject, message);
            }
        }

        return ResponseEntity.ok("Mail sent to all students.");
    }

}
