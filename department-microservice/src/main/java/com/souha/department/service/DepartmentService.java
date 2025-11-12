package com.souha.department.service;

import com.souha.department.dto.DepartmentDto;
public interface DepartmentService {
    DepartmentDto getDepartmentByCode(String code);
}