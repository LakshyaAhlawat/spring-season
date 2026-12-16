package com.example.layered.student;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Long,Student>store=new ConcurrentHashMap<>();
    private final AtomicLong nextId=new AtomicLong(1);

    @Override
    public List<Student>findAll(){
        return store.values().stream().sorted(Comparator.comparing(Student::id)).toList();
    }
    @Override
    public Optional<Student>findById(Long id){
        return Optional.ofNullable(store.get(id));
    }
    @Override
    public Student save(Student student){
        Long id=(student.id()==null) ? nextId.getAndIncrement() : student.id();
        Student saved=new Student(id,student.name(),student.email());
        store.put(id, saved);
        return saved;
    }

    @Override
    public boolean existsById(Long id){
        return store.containsKey(id);
    }

    @Override
    public void deleteById(Long id){
        store.remove(id);
    }
}
