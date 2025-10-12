package com.mateusz.workforce.workforce_management_api.repository;

import com.mateusz.workforce.workforce_management_api.entity.Employee;

import java.util.List;

public interface EmployeeRepository {
    List<Employee> findAll();

    Employee findById(long id);

    Employee save(Employee employee);

    void deleteById(long id);




}
