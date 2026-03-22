package com.ems.employeeManagementSystem.service;

import com.ems.employeeManagementSystem.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(int id);

    String deleteById(int id);

    Employee saveNewEmployee(Employee theEmployee);

    Employee updateEmployee(Employee theEmployee,int employId);

}
