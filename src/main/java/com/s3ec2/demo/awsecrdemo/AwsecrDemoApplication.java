package com.s3ec2.demo.awsecrdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class AwsecrDemoApplication {

    @GetMapping("/message")
    public String getMessage(){
        return "Welcome to AWS ECR";
    }

    public static void main(String[] args) {
        SpringApplication.run(AwsecrDemoApplication.class, args);
    }

}
