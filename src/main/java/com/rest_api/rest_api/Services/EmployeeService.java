package com.rest_api.rest_api.Services;

import com.rest_api.rest_api.CustomerException.DuplicateResourceException;
import com.rest_api.rest_api.CustomerException.ResourceNotFoundException;
import com.rest_api.rest_api.DTO.EmployeeDTO;
import com.rest_api.rest_api.Model.Employee;
import com.rest_api.rest_api.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee createEmployee(EmployeeDTO dto) {

        repository.findByEmail(dto.getEmail())
                .ifPresent(e -> {
                    throw new DuplicateResourceException("Email already exists");
                });

        Employee employee = Employee.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .department(dto.getDepartment())
                .build();

        return repository.save(employee);
    }

    public Employee getEmployee(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + id));
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee updateEmployee(Long id, EmployeeDTO dto) {

        Employee employee = getEmployee(id);

        employee.setName(dto.getName());
        employee.setDepartment(dto.getDepartment());

        return repository.save(employee);
    }

    public void deleteEmployee(Long id) {

        Employee employee = getEmployee(id);
        repository.delete(employee);
    }
}
