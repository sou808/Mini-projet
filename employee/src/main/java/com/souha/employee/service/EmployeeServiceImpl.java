package com.souha.employee.service;

import com.souha.employee.dto.EmployeeDto;
import com.souha.employee.entities.Employee;
import com.souha.employee.repo.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName()
        );
    }
}
