package com.rest_api.rest_api.Controller;

import com.rest_api.rest_api.DTO.EmployeeDTO;
import com.rest_api.rest_api.Model.Employee;
import com.rest_api.rest_api.Response.ApiResponse;
import com.rest_api.rest_api.Services.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> create(
            @Valid @RequestBody EmployeeDTO dto) {

        Employee employee = service.createEmployee(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<Employee>builder()
                        .success(true)
                        .message("Employee created successfully")
                        .data(employee)
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> get(@PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponse.<Employee>builder()
                        .success(true)
                        .message("Employee fetched successfully")
                        .data(service.getEmployee(id))
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee>>> getAll() {

        return ResponseEntity.ok(
                ApiResponse.<List<Employee>>builder()
                        .success(true)
                        .message("Employees fetched successfully")
                        .data(service.getAllEmployees())
                        .timestamp(LocalDateTime.now())
                        .build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO dto) {

        return ResponseEntity.ok(
                ApiResponse.<Employee>builder()
                        .success(true)
                        .message("Employee updated successfully")
                        .data(service.updateEmployee(id, dto))
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable Long id) {

        service.deleteEmployee(id);

        return ResponseEntity.ok(
                ApiResponse.builder()
                        .success(true)
                        .message("Employee deleted successfully")
                        .timestamp(LocalDateTime.now())
                        .build());
    }
}