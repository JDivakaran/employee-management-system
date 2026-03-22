package com.ems.employeeManagementSystem.controller;

import com.ems.employeeManagementSystem.exception.ResourceNotFoundException;
import com.ems.employeeManagementSystem.model.Employee;
import com.ems.employeeManagementSystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/employees")
    public List<Employee> findAll(){
        return service.findAll();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee findById(@PathVariable int employeeId){
//        Employee employee = service.findById(employeeId)
//                .orElseThrow(() ->
//                        new ResourceNotFoundException("Employee not found with id : " + employeeId));
        return service.findById(employeeId);
    }

    @PostMapping("/employees")
    public Employee saveEmployee(@RequestBody Employee tempEmployee){
//        tempEmployee.setId(0);
        return service.saveNewEmployee(tempEmployee);
    }


    @PutMapping("/employees/{employeeId}")
    public Employee saveEmployee(@PathVariable int employeeId ,@RequestBody Employee tempEmployee){
//        Employee existingEmployee=service.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Employee not found"));
//
//        if(tempEmployee.getFirstName()!=null){
//            existingEmployee.setFirstName(tempEmployee.getFirstName());
//        }
//        if(tempEmployee.getLastName()!=null){
//            existingEmployee.setLastName(tempEmployee.getLastName());
//        }
//        if(tempEmployee.getEmail()!=null){
//            existingEmployee.setEmail(tempEmployee.getEmail());
//        }
//        return service.saveEmployee(existingEmployee);
        return service.updateEmployee(tempEmployee,employeeId);
    }

//    @PutMapping("/Employees")
//    public Employee updateEmployee(@RequestBody Employee theEmployee) {
//
//        Employee dbEmployee = service.saveEmployee(theEmployee);
//
//        return dbEmployee;
//    }

    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId){
//        service.deleteById(employeeId);
//        return "Employee "+employeeId+" is deleted";
        return service.deleteById(employeeId);
    }

}
