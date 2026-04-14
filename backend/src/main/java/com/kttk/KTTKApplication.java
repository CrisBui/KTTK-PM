package com.kttk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.kttk")
public class KTTKApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(KTTKApplication.class, args);
        System.out.println("=================================================");
        System.out.println("  KTTK Backend Started on http://localhost:8080");
        System.out.println("  API Base: http://localhost:8080/api/");
        System.out.println("=================================================");
    }
}
