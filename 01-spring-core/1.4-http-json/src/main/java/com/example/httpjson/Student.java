package com.example.httpjson;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDate;

public record Student(
          Long id,
          String name,
          @JsonIgnore String password,
         LocalDate startDate,
         boolean verified) {
 }
