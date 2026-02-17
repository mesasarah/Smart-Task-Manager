package com.example.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.logging.Logger;

@SpringBootApplication
@EnableJpaAuditing
public class TaskManagerApplication {

    private static final Logger log = Logger.getLogger(TaskManagerApplication.class.getName());

    public static void main(String[] args) {
        SpringApplication.run(TaskManagerApplication.class, args);
        log.info("=================================================");
        log.info("  Smart Task Management System started!");
        log.info("  API: http://localhost:8080/api/tasks");
        log.info("=================================================");
    }
}
