package com.mateusz.workforce.workforce_management_api.service;

import com.mateusz.workforce.workforce_management_api.entity.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> findAll();

    Employee findById(long theId);


    Employee save(Employee theEmployee);

    void deleteById(long theId);


}
