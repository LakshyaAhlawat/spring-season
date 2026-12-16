
package com.example.layered.student;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> list(String name) {
        return repository.findAll().stream()
                .filter(s -> name == null ||
                        s.name().equalsIgnoreCase(name))
                .toList();
    }

    public Student get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student create(Student input) {
        return repository.save(
                new Student(null, input.name(), input.email()));
    }

    public Student update(Long id, Student input) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }

        return repository.save(
                new Student(id, input.name(), input.email()));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }

        repository.deleteById(id);
    }
}
