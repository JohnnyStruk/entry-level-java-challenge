package com.challenge.api.service;
import com.challenge.api.model.Employee;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ServiceImplementation implements EmployeeServiceLayer {
    private final Map<UUID, Employee> mockData = new HashMap<>();
    @Override
    public List<Employee> getAllEmployees() {
        ArrayList<Employee> employees = new ArrayList<>(mockData.values());
        return employees;
    }

    @Override
    public Employee getEmployeeByUuid(UUID uuid) {
        return mockData.get(uuid);
    }

    @Override
    public Employee createEmployee(Employee employee) {
        employee.setUuid(UUID.randomUUID());
        mockData.put(employee.getUuid(), employee);
        return employee;
    }
}