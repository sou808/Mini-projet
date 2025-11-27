package com.souha.employee.service;

import com.souha.employee.dto.DepartmentDto;
import org.springframework.stereotype.Component;

// Classe fallback pour Feign Client
@Component
public class DeptFallback implements APIClient {

    @Override
    public DepartmentDto getDepByCode(String depCode) {
        // Retourne un département par défaut si le service est down
        DepartmentDto fallbackDepartment = new DepartmentDto();
        fallbackDepartment.setDepCode(depCode);
        fallbackDepartment.setDepName("Undefined"); // ou "Service unavailable"
        fallbackDepartment.setId(null);

        return fallbackDepartment;
    }
}
