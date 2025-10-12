package com.mateusz.workforce.workforce_management_api.service;

import com.mateusz.workforce.workforce_management_api.entity.Employee;
import com.mateusz.workforce.workforce_management_api.exception.EmployeeNotFoundException;
import com.mateusz.workforce.workforce_management_api.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeserviceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeserviceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;

    }


    @Override
    public List<Employee> findAll() {
        // delegates to EmployeeRepositoryImpl.findAll()
        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(long theId) {
        Employee employee = employeeRepository.findById(theId);
        if (employee == null) {
            throw new EmployeeNotFoundException("Employee id not found - " + theId);
        }
        return employee;

    }

    @Override
    @Transactional
    public Employee save(Employee theEmployee) {
        return employeeRepository.save(theEmployee);
    }

    @Override
    @Transactional
    public void deleteById(long id) {
        // ensure it exists (prevents IllegalArgumentException in remove)
        Employee emp = employeeRepository.findById(id);
        if (emp == null) {
            throw new EmployeeNotFoundException("Employee id not found - " + id);
        }
        employeeRepository.deleteById(id);
    }
}
