package com.transport;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TransportManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(TransportManagementApplication.class, args);
        System.out.println("🚌 Transport Management System Started!");
        System.out.println("📡 REST API available at: http://localhost:8080");
        System.out.println("🌐 Web Interface: http://localhost:8080/index.html");
    }
}
