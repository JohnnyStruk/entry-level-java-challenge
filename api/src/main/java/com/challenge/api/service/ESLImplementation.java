package com.challenge.api.service;

import com.challenge.api.model.Employee;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ESLImplementation implements EmployeeServiceLayer{
    private final Map<UUID, Employee> mockData = new HashMap<>(); // mock data for the GET and POST functions

    @Override
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(mockData.values());
    }

    @Override
    public Employee getEmployeeByUuid(UUID uuid) {
        return mockData.get(uuid);
    }

    @Override
    public Employee createEmployee(Employee emp) {
        emp.setUuid(UUID.randomUUID());
        mockData.put(emp.getUuid(),emp);
        return emp;
    }
}
