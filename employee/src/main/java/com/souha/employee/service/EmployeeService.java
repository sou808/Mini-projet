package com.souha.employee.service;
import com.souha.employee.dto.APIResponseDto;
import com.souha.employee.dto.EmployeeDto;
public interface EmployeeService {
    APIResponseDto  getEmployeeById(Long id);

}