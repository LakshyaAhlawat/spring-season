package com.example.httpjson;

import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tools.jackson.databind.json.JsonMapper;

@SpringBootApplication
public class HttpjsonApplication {

    public static void main(String[] args) {
        SpringApplication.run(HttpjsonApplication.class, args);
    }

    @Bean
    CommandLineRunner demo(JsonMapper mapper) {
        return args -> {
            // 1) Java object -> JSON text (serialization: what a response does)
            Student asha = new Student(1L, "Asha", "secret123", LocalDate.of(2027, 1, 12), true);
            String json = mapper.writeValueAsString(asha);
            System.out.println("OUT: " + json);

            // 2) JSON text -> Java object (deserialization: what a request body does)
            String incoming = """
                {"id":2,"name":"Ravi","startDate":"2027-01-15","verified":false}
                """;
            Student ravi = mapper.readValue(incoming, Student.class);
            System.out.println("IN: " + ravi);
        };
    }
}
