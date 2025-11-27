package com.souha.employee.service;

import com.souha.employee.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Nom du microservice department et fallback
@FeignClient(name = "department-service", url = "http://localhost:9095")
//@FeignClient(name = "department-service", url = "http://localhost:9095", fallback = DeptFallback.class)
public interface APIClient {

    @GetMapping("/api/departments/{depCode}")
    DepartmentDto getDepByCode(@PathVariable("depCode") String depCode);

}
