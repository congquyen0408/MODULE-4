package com.example.baitapss2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.baitapss2", "controller", "model", "repository", "service"})
public class BaitapSs2Application {

    public static void main(String[] args) {
        SpringApplication.run(BaitapSs2Application.class, args);
    }
}