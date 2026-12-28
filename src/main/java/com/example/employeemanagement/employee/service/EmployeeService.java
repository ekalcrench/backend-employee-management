package com.example.employeemanagement.employee.service;

import org.springframework.stereotype.Service;

import com.example.employeemanagement.employee.repository.EmployeeRepository;
import com.example.employeemanagement.employee.dto.CreateEmployeeDTO;
import com.example.employeemanagement.employee.dto.EmployeeResponse;
import com.example.employeemanagement.employee.dto.UpdateEmployeeDTO;
import com.example.employeemanagement.employee.entity.Employee;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {
	private final EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	public List<EmployeeResponse> findAll() {
		return employeeRepository.findAll().stream().map(this::toResponse).toList();
	}

	public EmployeeResponse findById(UUID id) {
		Employee employee = getEmployeeOrThrow(id);

		return toResponse(employee);
	}

	public EmployeeResponse create(CreateEmployeeDTO request) {
		if (employeeRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}

		Employee employee = new Employee();

		employee.setName(request.getName());
		employee.setEmail(request.getEmail());
		employee.setAddress(request.getAddress());

		Employee savedEmployee = employeeRepository.save(employee);

		return toResponse(savedEmployee);
	}

	public EmployeeResponse update(UUID id, UpdateEmployeeDTO request) {
		Employee employee = getEmployeeOrThrow(id);

		if (!employee.getEmail().equals(request.getEmail()) && employeeRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}

		employee.setName(request.getName());
		employee.setEmail(request.getEmail());
		employee.setAddress(request.getAddress());

		Employee updatedEmployee = employeeRepository.save(employee);

		return toResponse(updatedEmployee);
	}

	public void delete(UUID id) {
		Employee employee = getEmployeeOrThrow(id);

		employeeRepository.delete(employee);

	}

	private Employee getEmployeeOrThrow(UUID id) {
		return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
	}

	private EmployeeResponse toResponse(Employee employee) {
		return new EmployeeResponse(employee.getId(), employee.getName(), employee.getEmail(), employee.getAddress(),
				employee.getCreatedAt(), employee.getUpdatedAt());
	}

}
