package com.souha.department;

import com.souha.department.entities.Department;
import com.souha.department.repos.DepartmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DepartmentMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DepartmentMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(DepartmentRepository departmentRepository) {
        return args -> {
            departmentRepository.save(Department.builder()
                    .depName("Informatique")
                    .depCode("IT")
                    .build());
            departmentRepository.save(Department.builder()
                    .depName("Commercial")
                    .depCode("Comm")
                    .build());
            System.out.println(">>> Départements insérés !");

        };
    }
}
