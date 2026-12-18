package com.example.courseapi.course;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class CourseService{
    private static final Logger log=LoggerFactory.getLogger(CourseService.class);
    private static final Pattern COURSE_CODE_PATTERN=Pattern.compile("[A-Za-z]{2,4}[0-9]{3}");
    private final CourseRepository repository;
    public CourseService(CourseRepository repository){
        this.repository=repository;
    }

    public List<Course>findAll(String titleFilter , Integer creditsFilter){
        log.debug("Listing courses with titleFilter={} and creditsFilter={}",
                titleFilter, creditsFilter);
        
        String titleQuery=titleFilter==null ? "" : titleFilter.strip().toLowerCase(Locale.ROOT);
        
        return repository.findAll().stream()
               .filter(course->course.title().toLowerCase(Locale.ROOT).contains(titleQuery))
               .filter(course->creditsFilter==null || creditsFilter.equals(course.credits()))
               .toList();
    }

    public Course findById(Long id){
        log.debug("Looking up course with id={}", id);
        return repository.findById(id).orElseThrow(() -> new CourseNotFoundException(id));
    }

    public synchronized Course create(Course input){
        Course course=validateAndNormalize(input,null);
        ensureCodeAvailable(course);

        Course saved=repository.save(course);
        log.info("Created course id={} code={}", saved.id(), saved.code());
        return saved;
    }

    public synchronized Course update(Long id,Course input){
        Course course=validateAndNormalize(input, id);
        requireExistingCourse(id);
        ensureCodeAvailable(course);

        Course saved=repository.save(course);
        log.info("Updated course id={} code={}", saved.id(), saved.code());
        return saved;
    }

    public synchronized void delete(Long id) {
        requireExistingCourse(id);
        repository.deleteById(id);
        log.info("Deleted course id={}", id);
    }

    public long count() {
        return repository.count();
    }

    private Course validateAndNormalize(Course input, Long idToSave){
        if(input==null || input.code()==null || input.code().isBlank()){
            throw new InvalidCourseException("Course Code is required");
        }
        String code=input.code().strip();
        if(!COURSE_CODE_PATTERN.matcher(code).matches()){
            throw new InvalidCourseException(
                    "Course code must contain 2 to 4 letters followed by exactly 3 digits");
        }
        if(input.title()==null || input.title().isBlank()){
            throw new InvalidCourseException("Course title is required");
        }
        Integer credits=input.credits();
        if(credits==null){
            throw new InvalidCourseException("Course credits are required");
        }
        if (credits < 1 || credits > 5) {
            throw new InvalidCourseException("Course credits must be between 1 and 5");
        }
        return new Course(idToSave,code.toUpperCase(Locale.ROOT),input.title().strip(),credits);
    }

    private void requireExistingCourse(Long id){
        if(!repository.existsById(id)){
            throw new CourseNotFoundException(id);
        }
    }

    private void ensureCodeAvailable(Course course){
        Optional<Course> owner=repository.findByCodeIgnoreCase(course.code());
        if(owner.isPresent() && !owner.get().id().equals(course.id())){
            log.warn("Duplicate course code={}", course.code());
            throw new DuplicateCodeException(course.code());
        }

    }


}
