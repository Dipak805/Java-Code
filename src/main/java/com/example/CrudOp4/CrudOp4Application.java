package com.example.CrudOp4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication

@ComponentScan({"com.demo.controller","com.demo.service","com.demo.model","com.demo.util","com.demo.dao","com.example.CrudOp4"})

public class CrudOp4Application {

    public static void main(String[] args) {
        SpringApplication.run(CrudOp4Application.class, args);
    }
}
