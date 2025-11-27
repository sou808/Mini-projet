package com.souha.employee.restController;

import com.souha.employee.config.Configuration;
import com.souha.employee.dto.APIResponseDto;
import com.souha.employee.dto.EmployeeDto;
import com.souha.employee.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@AllArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    private Configuration configuration;

    // ---- Endpoint pour récupérer un employé par ID ----
    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getEmployeeById(@PathVariable("id") Long id) {
        return new ResponseEntity<>(employeeService.getEmployeeById(id), HttpStatus.OK);
    }

    // ---- Endpoint pour lire les infos de config ----
    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.ok(configuration.getName() + " " + configuration.getEmail());
    }
}
