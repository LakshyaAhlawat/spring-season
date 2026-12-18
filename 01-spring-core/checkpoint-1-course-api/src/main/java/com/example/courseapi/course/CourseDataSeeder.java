package com.example.courseapi.course;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CourseDataSeeder implements CommandLineRunner {

    private static final Logger log =
            LoggerFactory.getLogger(CourseDataSeeder.class);

    private final CourseService courseService;

    public CourseDataSeeder(CourseService courseService) {
        this.courseService = courseService;
    }

    @Override
    public void run(String... args) {
        courseService.create(new Course(null, "ECE301", "Signals and Systems", 4));
        courseService.create(new Course(null, "CSE201", "Data Structures", 3));
        courseService.create(new Course(null, "MAT101", "Engineering Mathematics", 4));

        log.info("Seeded 3 courses");
    }
}
