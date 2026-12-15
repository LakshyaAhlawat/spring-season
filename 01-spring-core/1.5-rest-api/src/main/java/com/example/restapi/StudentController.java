package com.example.restapi;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public StudentController() {
        save(new Student(null, "Asha", "asha@example.com"));
        save(new Student(null, "Ravi", "ravi@example.com"));
    }

    @GetMapping
    public List<Student> list(
            @RequestParam(required = false) String name) {
        return students.values().stream()
                .filter(s -> name == null || s.name().equalsIgnoreCase(name))
                .sorted(Comparator.comparing(Student::id))
                .toList();
    }

    @GetMapping("/{id}")        // notes, S4 line 35
    public ResponseEntity<Student> get(@PathVariable Long id) {
        Student student = students.get(id);
        return student == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(student);
    }

    private Student save(Student student) {
        long id = nextId.getAndIncrement();
        Student saved=new Student(
            id,student.name(),student.email()
        );
        students.put(id, saved);
        return saved;

    }

    @PostMapping
    public ResponseEntity<Student>create(@RequestBody Student body){
        Student saved=save(body);
        URI location=URI.create("/students/"+saved.id());
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student>replace(
        @PathVariable Long id,
        @RequestBody Student body
    ){
        if(!students.containsKey(id)){
            return ResponseEntity.notFound().build();
        }
        Student updated=new Student(
            id,
            body.name(),
            body.email()
        );
        students.put(id,updated);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable Long id){
        return students.remove(id)==null ? 
               ResponseEntity.notFound().build() : 
               ResponseEntity.noContent().build();
    }
}
