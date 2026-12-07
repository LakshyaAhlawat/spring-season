package com.example.intro;

import org.springframework.stereotype.Service;

@Service 
public class StudentService{
    private final MessageSender sender;

    public StudentService(MessageSender sender){
        this.sender=sender;
    }
    public void register(String name){
        System.out.println("Saved student" + name);
        sender.send(name, "Welcome!");
    }
}
