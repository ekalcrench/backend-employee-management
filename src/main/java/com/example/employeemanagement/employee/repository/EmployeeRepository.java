package com.example.employeemanagement.employee.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employeemanagement.employee.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, UUID>  {
	boolean existsByEmail(String email);

}
