package com.challenge.api.service;

import com.challenge.api.model.Employee;

import java.util.List;
import java.util.UUID;

public interface EmployeeServiceLayer {
    List<Employee> getAllEmployees();
    Employee getEmployeeByUuid(UUID uuid);
    Employee createEmployee(Employee employee);
}