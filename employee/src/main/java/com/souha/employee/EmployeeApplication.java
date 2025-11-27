package com.souha.employee;

import com.souha.employee.entities.Employee;
import com.souha.employee.repo.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
/*import org.springframework.web.reactive.function.client.WebClient;*/

@EnableFeignClients
@SpringBootApplication
public class EmployeeApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(EmployeeRepository employeeRepository) {
        return args -> {
            employeeRepository.save(Employee.builder()
                    .firstName("Souha")
                    .lastName("Jemai")
                    .depCode("IT")
                    .build());
        };
    }

    // ✅ Déclare WebClient comme bean pour Spring
    /*@Bean
    public WebClient webClient() {
        return WebClient.builder().build();
    }*/
}
