package com.krystoff.studentmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementApplication {
    public static void main(String[] args) {

        System.out.println("Hello People!");
        System.out.println("Lets get started");
        SpringApplication.run(StudentManagementApplication.class, args);
    }

}
