package com.microservice.studen.service;

import com.microservice.studen.entities.Student;
import com.microservice.studen.persistence.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServicelmpl implements IStudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Student> finAll() {
        return (List<Student>) studentRepository.findAll();
    }

    @Override
    public Student finById(Long id) {
        return studentRepository.findById(id).orElseThrow();
    }

    @Override
    public void save(Student student) {
        studentRepository.save(student);
    }

    @Override
    public List<Student> finByIdCourse(Long idCourse) {
        return studentRepository.findAllStudent(idCourse);
    }

    @Override
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }
}