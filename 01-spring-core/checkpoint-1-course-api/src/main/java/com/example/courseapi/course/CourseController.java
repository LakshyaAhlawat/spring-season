package com.example.courseapi.course;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    public CourseController(CourseService courseService){
        this.courseService=courseService;
    }

    @GetMapping
    public List<Course>findAll(
        @RequestParam(name = "title",required = false) String title,
        @RequestParam(name = "credits",required = false) Integer credits
    ){
        return courseService.findAll(title, credits);
    }

    @GetMapping("/{id}")
    public Course findById(@PathVariable("id") Long id){
        return courseService.findById(id);
    }

    @GetMapping("/count")
    public Map<String,Long>count(){
        return Map.of("count",courseService.count());
    }

    @PostMapping
    public ResponseEntity<Course>create(@RequestBody Course input){
        Course saved=courseService.create(input);
        URI location=ServletUriComponentsBuilder.fromCurrentRequestUri()
                     .path("/{id}")
                     .buildAndExpand(saved.id())
                     .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public Course update(@PathVariable("id") Long id , @RequestBody Course input){
        return courseService.update(id, input);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable("id") Long id){
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
