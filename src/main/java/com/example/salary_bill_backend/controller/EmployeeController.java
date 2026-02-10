package com.example.salary_bill_backend.controller;

import com.example.salary_bill_backend.model.Employee;
import com.example.salary_bill_backend.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*") // Allows React to connect
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @PostMapping("/updateTax")
    @Transactional
    public String updateTax(@RequestBody Map<String, Object> payload) {
        try {
            // Safe conversion for JavaScript numbers
            int personNo = ((Number) payload.get("personNo")).intValue();
            double itaxPercent = ((Number) payload.get("itaxPercent")).doubleValue();
            double netAmount = ((Number) payload.get("netAmount")).doubleValue();

            Employee emp = employeeRepository.findById(personNo).orElse(null);
            if (emp != null) {
                emp.setItaxPercent(itaxPercent);
                emp.setNetAmount(netAmount);
                emp.setStatus("ITAX CALCULATED");
                employeeRepository.save(emp);
                return "✅ Tax details updated successfully for " + emp.getName();
            }
            return "❌ Employee not found!";
        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error updating tax: " + e.getMessage();
        }
    }

    @PostMapping("/saveBill")
    @Transactional
    public String saveBill(@RequestBody Map<String, Object> payload) {
        try {
            String billNo = (String) payload.get("billNo");
            String billDate = (String) payload.get("billDate");
            List<Integer> employeeIds = (List<Integer>) payload.get("employeeIds");

            for (Integer id : employeeIds) {
                Employee emp = employeeRepository.findById(id).orElse(null);
                if (emp != null) {
                    emp.setBillNo(billNo);
                    emp.setBillDate(billDate);
                    emp.setStatus("BILL GENERATED");
                    employeeRepository.save(emp);
                }
            }
            return "✅ Bill details saved successfully!";
        } catch (Exception e) {
            return "❌ Error saving bill: " + e.getMessage();
        }
    }

    @PostMapping("/saveDv")
    @Transactional
    public String saveDv(@RequestBody Map<String, Object> payload) {
        try {
            String dvNo = (String) payload.get("dvNo");
            String dvDate = (String) payload.get("dvDate");
            List<Integer> employeeIds = (List<Integer>) payload.get("employeeIds");

            for (Integer id : employeeIds) {
                Employee emp = employeeRepository.findById(id).orElse(null);
                if (emp != null) {
                    emp.setDvNo(dvNo);
                    emp.setDvDate(dvDate);
                    emp.setStatus("DV GENERATED");
                    employeeRepository.save(emp);
                }
            }
            return "✅ DV details saved successfully!";
        } catch (Exception e) {
            return "❌ Error saving DV: " + e.getMessage();
        }
    }
}