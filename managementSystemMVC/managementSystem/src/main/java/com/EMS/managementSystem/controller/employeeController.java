package com.EMS.managementSystem.controller;

import com.EMS.managementSystem.model.employee;
import com.EMS.managementSystem.service.employeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/employees")
public class employeeController {

    @Autowired
    private employeeService employeeservice;



    @GetMapping("/list")
    public String listEmployees(Model model){
//        List<employee> theEmployees=employeeservice.findAll();
        List<employee> theEmployees=employeeservice.findAllByOrderByLastNameAsc();
        model.addAttribute("employees",theEmployees);
        return "employees/list-employees";
    }


    @GetMapping("/showFormForUpdate")
    public String showFormForUpdate(@RequestParam("employeeId")int theId,Model model){
        Optional<employee> theEmployee=employeeservice.findById(theId);

        model.addAttribute("employee",theEmployee);

        return "employees/employee-form";
    }


    @GetMapping("/showFormForAdd")
    public String addEmployee(Model model){
        employee tempEmployee=new employee();
        model.addAttribute(tempEmployee);
        return "employees/employee-form";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") employee theEmployee){
        employeeservice.save(theEmployee);
        return "redirect:/employees/list";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("employeeId") int theId){
        employeeservice.deleteById(theId);
        return "redirect:/employees/list";
    }


}
