package com.microservice.studen.controller;

import com.microservice.studen.entities.Student;
import com.microservice.studen.service.IStudentService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private static final Logger log =
            LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private IStudentService studentService;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveStudent(@RequestBody Student student){

        log.info("Saving student: {}", student.getName());

        studentService.save(student);
    }

    @GetMapping("/all")
    public ResponseEntity<?> finAllStudent(){

        log.info("Listing all students");

        return ResponseEntity.ok(studentService.finAll());
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<?> finById(@PathVariable Long id){

        log.info("Searching student with ID: {}", id);

        return ResponseEntity.ok(studentService.finById(id));
    }

    @GetMapping("/search-by-course/{idCourse}")
    public ResponseEntity<?> finByIdCourse(@PathVariable Long idCourse){

        log.info("Searching students by course ID: {}", idCourse);

        return ResponseEntity.ok(studentService.finByIdCourse(idCourse));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id){

        log.warn("Deleting student with ID: {}", id);

        studentService.delete(id);

        return ResponseEntity.ok().build();
    }
}