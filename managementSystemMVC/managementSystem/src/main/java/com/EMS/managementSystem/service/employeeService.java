package com.EMS.managementSystem.service;

import com.EMS.managementSystem.model.employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface employeeService  extends JpaRepository<employee,Integer>{

//    void create(employee tempEmployee);
//
//    List<employee> findall();
//
//    employee findbyID(int id);
//
//    void delete(int id);

    public List<employee> findAllByOrderByLastNameAsc();
}
