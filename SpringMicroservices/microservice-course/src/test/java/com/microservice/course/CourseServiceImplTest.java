package com.microservice.course;

import com.microservice.course.entities.Course;
import com.microservice.course.persistence.ICourseRepository;
import com.microservice.course.service.CourseServiceImpl;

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
public class CourseServiceImplTest {

    @Mock
    private ICourseRepository repository;

    @InjectMocks
    private CourseServiceImpl service;

    // =========================
    // GUARDAR CURSO
    // =========================
    @Test
    void saveCourseTest() {

        Course course = new Course();
        course.setName("Base de Datos");

        when(repository.save(course))
                .thenReturn(course);

        service.save(course);

        verify(repository, times(1)).save(course);
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    @Test
    void finByIdTest() {

        Course course = new Course();
        course.setId(1L);
        course.setName("Programación");

        when(repository.findById(1L))
                .thenReturn(Optional.of(course));

        Course result = service.finById(1L);

        assertNotNull(result);
        assertEquals("Programación", result.getName());
    }

    // =========================
    // OBTENER TODOS
    // =========================
    @Test
    void finAllTest() {

        Course course1 = new Course();
        course1.setName("Matemáticas");

        Course course2 = new Course();
        course2.setName("Física");

        List<Course> courses = Arrays.asList(course1, course2);

        when(repository.findAll())
                .thenReturn(courses);

        List<Course> result = service.finAll();

        assertEquals(2, result.size());
    }
}