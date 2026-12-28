package com.example.employeemanagement.employee.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.employeemanagement.employee.dto.CreateEmployeeDTO;
import com.example.employeemanagement.employee.dto.EmployeeResponse;
import com.example.employeemanagement.employee.dto.UpdateEmployeeDTO;
import com.example.employeemanagement.employee.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@GetMapping
	public List<EmployeeResponse> findAll() {
		return employeeService.findAll();
	}

	@GetMapping("/{id}")
	public EmployeeResponse findById(@PathVariable UUID id) {
		return employeeService.findById(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public EmployeeResponse create(@Valid @RequestBody CreateEmployeeDTO request) {
		return employeeService.create(request);
	}

	@PutMapping("/{id}")
	public EmployeeResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateEmployeeDTO request) {

		return employeeService.update(id, request);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable UUID id) {
		employeeService.delete(id);
	}
}