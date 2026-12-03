package com.example.springtutorial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan("com.example.springtutorial.entity")
public class SpringTutorialApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringTutorialApplication.class, args);
    }
}