package com.example.courseapi.course;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateCodeException extends RuntimeException{
    public DuplicateCodeException(String code){
        super("Course code " + code + " already exists");
    }
}
