package com.souha.employee.service;

import com.souha.employee.dto.APIResponseDto;
import com.souha.employee.dto.DepartmentDto;
import com.souha.employee.dto.EmployeeDto;
import com.souha.employee.entities.Employee;
import com.souha.employee.repo.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository; // corrigé le nom

    private final APIClient apiClient; // Feign Client vers department-service

    @Override
    public APIResponseDto getEmployeeById(Long id) {
        String depName;

        // 1️⃣ Récupérer l'employé
        Employee employee = employeeRepository.findById(id) // utiliser l'instance
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // 2️⃣ Récupérer le département via Feign Client
        DepartmentDto departmentDto = apiClient.getDepByCode(employee.getDepCode());

        if (departmentDto == null)
            depName = "Undefined";
        else
            depName = departmentDto.getDepName();

        // 3️⃣ Mapper EmployeeDto
        EmployeeDto employeeDto = new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getDepCode(),
                depName
        );

        // 4️⃣ Préparer APIResponseDto
        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setEmployeeDto(employeeDto);
        apiResponseDto.setDepartmentDto(departmentDto);

        return apiResponseDto;
    }
}
