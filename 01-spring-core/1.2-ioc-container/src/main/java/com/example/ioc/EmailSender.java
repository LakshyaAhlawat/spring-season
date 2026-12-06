package com.example.ioc;

import org.springframework.stereotype.Component;

@Component 
public class EmailSender implements MessageSender {
    @Override 
    public void send(String to, String message){
        System.out.println("EMAIL to" + to + ": " + message);
    }
}
