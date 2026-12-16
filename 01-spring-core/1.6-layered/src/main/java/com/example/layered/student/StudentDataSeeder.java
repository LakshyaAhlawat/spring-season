
package com.example.layered.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StudentDataSeeder implements CommandLineRunner {

    private final StudentRepository repository;

    public StudentDataSeeder(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        repository.save(new Student(null, "Asha", "asha@example.com"));
        repository.save(new Student(null, "Ravi", "ravi@example.com"));
    }
}
