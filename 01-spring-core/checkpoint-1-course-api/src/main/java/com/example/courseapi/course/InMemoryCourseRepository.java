package com.example.courseapi.course;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryCourseRepository implements CourseRepository {

    private final ConcurrentHashMap<Long,Course> coursesById= new ConcurrentHashMap<>();
    private final AtomicLong idSequence=new AtomicLong();

    @Override
    public List<Course>findAll(){
        List<Course> courses=new ArrayList<>(coursesById.values());
        courses.sort(Comparator.comparing(Course::id));
        return courses;
    }

    @Override
    public Optional<Course>findById(Long id){
        return Optional.ofNullable(coursesById.get(id));
    }
    @Override
    public Optional<Course>findByCodeIgnoreCase(String code){
        return coursesById.values().stream().filter(course->course.code().equalsIgnoreCase(code)).findFirst();
    }
    @Override
    public Course save(Course course){
        Course courseToSave=course;
        if(course.id()==null){
            long generatedId=idSequence.incrementAndGet();
            courseToSave=new Course(
                generatedId,
                course.code(),
                course.title(),
                course.credits()
            );
        }
        coursesById.put(courseToSave.id(), courseToSave);
        return courseToSave;
    }

    @Override
    public boolean existsById(Long id){
        return coursesById.containsKey(id);
    }
    @Override
    public void deleteById(Long id){
        coursesById.remove(id);
    }
     @Override
    public long count() {
        return coursesById.size();
    }
}
