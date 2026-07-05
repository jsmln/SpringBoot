package com.springboot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private StudentRepository repository;

    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists to avoid duplicates
        if (repository.count() == 0) {
            System.out.println("Seeding database with sample students...");

            Student s1 = new Student();
            s1.setName("Juan Dela Cruz");
            s1.setEmail("juan@cics.edu.ph");

            Student s2 = new Student();
            s2.setName("Maria Santos");
            s2.setEmail("maria@cics.edu.ph");

            repository.save(s1);
            repository.save(s2);

            System.out.println("Database Seeding Completed.");
        }
    }
}