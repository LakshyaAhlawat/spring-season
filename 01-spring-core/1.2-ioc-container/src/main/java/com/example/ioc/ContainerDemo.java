package com.example.ioc;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ContainerDemo {

    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            StudentService service = context.getBean(StudentService.class);
            service.register("Asha");

            StudentService again = context.getBean(StudentService.class);
            System.out.println("Same object? " + (service == again));
        }
    }
}
