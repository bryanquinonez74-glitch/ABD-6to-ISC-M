package com.microservice.course.controller;

import com.microservice.course.entities.Course;
import com.microservice.course.service.ICourseService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/course")
public class CourseController {

    private static final Logger log =
            LoggerFactory.getLogger(CourseController.class);

    @Autowired
    private ICourseService courseService;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveStudent(@RequestBody Course course){

        log.info("Saving course: {}", course.getName());

        courseService.save(course);
    }

    @GetMapping("/all")
    public ResponseEntity<?> finAllStudent(){

        log.info("Listing all courses");

        return ResponseEntity.ok(courseService.finAll());
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<?> finById(@PathVariable Long id){

        log.info("Searching course with ID: {}", id);

        return ResponseEntity.ok(courseService.finById(id));
    }

    @GetMapping("/search-student/{idCourse}")
    public ResponseEntity<?> findStudentsByIdCourse(@PathVariable Long idCourse){

        log.info("Searching students by course ID: {}", idCourse);

        return ResponseEntity.ok(courseService.findStudentsByIdCourse(idCourse));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id){

        log.warn("Deleting course with ID: {}", id);

        courseService.delete(id);

        return ResponseEntity.ok().build();
    }
}