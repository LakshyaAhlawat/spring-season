package com.example.intro;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class SenderConfig{
    @Bean 
    @ConditionalOnProperty(name = "app.sender",havingValue = "email",matchIfMissing = true)
    MessageSender emailSender(){
        return new EmailSender();
    }

    @Bean 
    @ConditionalOnProperty (name = "app.sender",havingValue = "sms")
    MessageSender smsSender(){
        return new SmsSender();
    }
}
