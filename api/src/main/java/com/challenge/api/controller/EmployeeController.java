package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import java.util.List;
import java.util.UUID;

import com.challenge.api.service.EmployeeServiceLayer;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
    private final EmployeeServiceLayer employeeServiceLayer;

    public EmployeeController(EmployeeServiceLayer employeeServiceLayer) {
        this.employeeServiceLayer = employeeServiceLayer;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeServiceLayer.getAllEmployees();
    }

    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(UUID uuid) {
        Employee emp = employeeServiceLayer.getEmployeeByUuid(uuid);
        if (emp == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return emp;
    }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee emp) {
        return employeeServiceLayer.createEmployee(emp);
    }
}