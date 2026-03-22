package com.ems.employeeManagementSystem.service;

import com.ems.employeeManagementSystem.exception.ResourceNotFoundException;
import com.ems.employeeManagementSystem.repository.EmployeeRepository;
import com.ems.employeeManagementSystem.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(int id) {
                Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id : " + id));
        return employee;
    }

    @Override
    public String deleteById(int id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id : " + id));
        employeeRepository.deleteById(id);

        return "Employee "+id+" is deleted";
    }

    @Override
    public Employee saveNewEmployee(Employee theEmployee) {
        return employeeRepository.save(theEmployee);
    }

    @Override
    public Employee updateEmployee(Employee tempEmployee,int employeeId) {
        Employee existingEmployee=employeeRepository.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Employee not found"));

        if(tempEmployee.getFirstName()!=null){
            existingEmployee.setFirstName(tempEmployee.getFirstName());
        }
        if(tempEmployee.getLastName()!=null){
            existingEmployee.setLastName(tempEmployee.getLastName());
        }
        if(tempEmployee.getEmail()!=null){
            existingEmployee.setEmail(tempEmployee.getEmail());
        }
        return employeeRepository.save(existingEmployee);
    }


}
