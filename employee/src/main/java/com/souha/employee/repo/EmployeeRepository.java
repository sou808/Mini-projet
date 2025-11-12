package com.souha.employee.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.souha.employee.entities.Employee;
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}