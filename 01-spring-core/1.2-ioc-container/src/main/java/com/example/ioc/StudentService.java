package com.example.ioc;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.time.Clock;
import java.time.LocalTime;
import org.springframework.stereotype.Component;

@Component 
public class StudentService{
    private final MessageSender sender;
    private final Clock clock;

    public StudentService(MessageSender sender,Clock clock){
        this.sender=sender;
        this.clock=clock;
    }

    @PostConstruct 
    void init(){
        System.out.println("StudentService ready, sender = " + sender.getClass().getSimpleName());
    }

    public void register(String name){
        System.out.println("Saved student " + name + " at " + LocalTime.now(clock));
        sender.send(name, "Welcome!");
    }

    @PreDestroy 
    void shutdown(){
        System.out.println("StudentService shutting down");
    }
}
