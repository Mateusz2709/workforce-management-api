package com.mateusz.workforce.workforce_management_api.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.mateusz.workforce.workforce_management_api.entity.Employee;
import com.mateusz.workforce.workforce_management_api.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private final EmployeeService employeeService;

    // Convert java objects to JSON and JSON to java objects
    private final ObjectMapper objectMapper;

    // inject properties for: developer.name, info.app.name, nfo.app.version, info.app.description
    @Value("${developer.name:unknown}")
    private String devName;
    @Value("${info.app.name:app}")
    private String appName;
    @Value("${info.app.version:0.0.0}")
    private String version;
    @Value("${info.app.description:no description}")
    private String description;




    @Autowired
    public EmployeeRestController(EmployeeService employeeService, ObjectMapper objectMapper){
        this.employeeService = employeeService;
        this.objectMapper = objectMapper;

    }

    // expose endpoint for "app info"

    @GetMapping("/appinfo")
    public Map<String, String> getAppInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("App name", appName);
        info.put("version", version);
        info.put("Description", description);
        info.put("Developer", devName);
        return  info;

    }

    // exposes "/employees" and return a list of employees

    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    // add mapping for GET /employees{employeeId}

    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable long employeeId){
        // Service will throw EmployeeNotFoundException if missing
        return employeeService.findById(employeeId);
    }

    // add mapping for POST /employee - add new employee

    @PostMapping("/employees")
        public Employee addEmployee(@RequestBody Employee theEmployee){
            // also just in case they pass and id in JSON - set it to 0
            // this is to force a save of new item instead of update

            theEmployee.setId(0);

            Employee dbEmployee = employeeService.save(theEmployee);

            return dbEmployee;


        }

        // add mapping for PUT /employee - update existing employee
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee){
        Employee dbEmployee = employeeService.save(theEmployee);

        return dbEmployee;
    }

    // add mapping for PATCH /employee/{employeeId} - patch employee ... partial update

    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(@PathVariable long employeeId, @RequestBody Map<String, Object> patchPayLoad){
        // reject id in payload => this is a 400 client error
        if (patchPayLoad.containsKey("id")){
            throw new IllegalArgumentException("Employee id not allowed in request body - " + employeeId);

        }
        // will throw EmployeeNotFoundException if not found
        Employee theEmployee = employeeService.findById(employeeId);

        Employee patchedEmployee = apply(patchPayLoad, theEmployee);

        Employee dbEmployee = employeeService.save(patchedEmployee);

        return dbEmployee;
    }

    private Employee apply(Map<String, Object> patchPayLoad, Employee theEmployee) {

        // convert employee object to a JSON node
        ObjectNode employeeNode = objectMapper.convertValue(theEmployee, ObjectNode.class);

        // convert the patchPayLoad map to a JSON node
        ObjectNode patchNode = objectMapper.convertValue(patchPayLoad, ObjectNode.class);

        // Merge the patch updates into the employee node
        employeeNode.setAll(patchNode);

        return objectMapper.convertValue(employeeNode, Employee.class);
    }

    // add mapping for DELETE /employee/{employeeId} - delete employee

    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable long employeeId){
        // service will throw if not found
        employeeService.deleteById(employeeId);

        return "Deleted employee with " + employeeId + " id.";

    }




}

