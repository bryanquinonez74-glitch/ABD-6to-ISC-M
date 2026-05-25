package com.microservice.course.persistence;

import com.microservice.course.entities.Course;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository // no es obligatorio pero es bueno tenerlo de manera explicita
public interface ICourseRepository extends CrudRepository<Course, Long> {
}
