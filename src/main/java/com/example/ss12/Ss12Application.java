package com.example.ss12;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class Ss12Application {

    public static void main(String[] args) {
        SpringApplication.run(Ss12Application.class, args);
    }

    @PostConstruct
    public void init() {
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
}