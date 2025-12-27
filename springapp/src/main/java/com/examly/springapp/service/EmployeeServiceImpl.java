package com.examly.springapp.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.examly.springapp.model.Employee;


import java.util.ArrayList;
import java.util.HashMap;

import java.util.Map;


@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Map<Long, Employee> EMPLOYEE_STORE = new HashMap<>();
    private static long ID_COUNTER = 1;

    @Override
    public Employee addEmployee(Employee employee) {
        employee.setId(ID_COUNTER);
        EMPLOYEE_STORE.put(ID_COUNTER, employee);
        ID_COUNTER++;
        return employee;
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return EMPLOYEE_STORE.get(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(EMPLOYEE_STORE.values());
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = EMPLOYEE_STORE.get(id);
        if (existing != null) {
            existing.setEmpCode(employee.getEmpCode());
            existing.setName(employee.getName());
            existing.setEmail(employee.getEmail());
            existing.setDepartment(employee.getDepartment());
        }
        return existing;
    }
}
