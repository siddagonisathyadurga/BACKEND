package com.example.salary_bill_backend.controller;

import com.example.salary_bill_backend.model.Employee;
import com.example.salary_bill_backend.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // allow all frontend origins
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // 1️⃣ Fetch all employees
    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // 2️⃣ Create a new employee
    @PostMapping("/employees")
    @Transactional
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // 3️⃣ Simulated endpoint for bills (no DB table needed)
    @GetMapping("/bills")
    public Map<String, Object> getAllBills() {
        List<Employee> employees = employeeRepository.findAll();
        Map<String, Object> response = new HashMap<>();

        response.put("status", "success");
        response.put("message", "Bills fetched successfully");
        response.put("bills", employees); // using employee data as bill data

        return response;
    }
}
