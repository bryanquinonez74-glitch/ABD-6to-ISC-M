package com.microservice.studen.service;

import com.microservice.studen.entities.Student;

import java.util.List;

public interface IStudentService {

    List<Student> finAll();

    Student finById(Long id);

    void save(Student student);

    List<Student> finByIdCourse(Long idCourse);

    void delete(Long id);
}