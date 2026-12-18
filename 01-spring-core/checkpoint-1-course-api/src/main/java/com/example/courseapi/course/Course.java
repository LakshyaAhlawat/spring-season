package com.example.courseapi.course;

public record Course(
    Long id,
    String code,
    String title,
    Integer credits
){}
