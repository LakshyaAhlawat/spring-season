package com.example.courseapi.course;

import java.util.List;
import java.util.Optional;

public interface CourseRepository{
    List<Course>findAll();
    Optional<Course>findById(Long id);
    Optional<Course>findByCodeIgnoreCase(String code);
    Course save(Course course);
    boolean existsById(Long id);
    void deleteById(Long id);
    long count();
}
