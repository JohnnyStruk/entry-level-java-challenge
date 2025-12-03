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
    // initialize instance of service layer
    private final EmployeeServiceLayer employeeServiceLayer;

    public EmployeeController(EmployeeServiceLayer employeeServiceLayer) {
        this.employeeServiceLayer = employeeServiceLayer;
    }

    // perform API GET function with no unique endpoint
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeServiceLayer.getAllEmployees();
    }

    // perform API GET function with a unique endpoint
    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(UUID uuid) {
        Employee emp = employeeServiceLayer.getEmployeeByUuid(uuid);
        if (emp == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return emp;
    }

    // perform API POST function
    @PostMapping
    public Employee createEmployee(@RequestBody Employee emp) {
        return employeeServiceLayer.createEmployee(emp);
    }
}