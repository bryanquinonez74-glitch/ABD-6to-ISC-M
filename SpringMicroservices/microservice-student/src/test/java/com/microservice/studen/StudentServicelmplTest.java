package com.microservice.studen;

import com.microservice.studen.entities.Student;
import com.microservice.studen.persistence.StudentRepository;
import com.microservice.studen.service.StudentServicelmpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class StudentServicelmplTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentServicelmpl service;

    // =========================
    // GUARDAR ESTUDIANTE
    // =========================
    @Test
    void saveStudentTest() {

        Student student = new Student();
        student.setName("Carlos");

        when(repository.save(student))
                .thenReturn(student);

        service.save(student);

        verify(repository, times(1)).save(student);
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    @Test
    void finByIdTest() {

        Student student = new Student();
        student.setId(1L);
        student.setName("Juan");

        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = service.finById(1L);

        assertNotNull(result);
        assertEquals("Juan", result.getName());
    }

    // =========================
    // OBTENER TODOS
    // =========================
    @Test
    void finAllTest() {

        Student student1 = new Student();
        student1.setName("Luis");

        Student student2 = new Student();
        student2.setName("Ana");

        List<Student> students =
                Arrays.asList(student1, student2);

        when(repository.findAll())
                .thenReturn(students);

        List<Student> result = service.finAll();

        assertEquals(2, result.size());
    }

    // =========================
    // BUSCAR POR CURSO
    // =========================
    @Test
    void finByIdCourseTest() {

        Student student1 = new Student();
        student1.setName("Pedro");

        Student student2 = new Student();
        student2.setName("Laura");

        List<Student> students =
                Arrays.asList(student1, student2);

        when(repository.findAllStudent(1L))
                .thenReturn(students);

        List<Student> result =
                service.finByIdCourse(1L);

        assertEquals(2, result.size());
    }
}