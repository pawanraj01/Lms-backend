
package com.lms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LmsBackendApplication {

    public static void main(String[] args) {
        System.out.println("Starting LMS Backend Application...");
        SpringApplication.run(LmsBackendApplication.class, args);
    }
}
